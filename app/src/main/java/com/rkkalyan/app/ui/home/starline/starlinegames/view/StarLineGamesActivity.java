package com.rkkalyan.app.ui.home.starline.starlinegames.view;

import android.app.Activity;
import android.content.Intent;
import android.view.View;

import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;

import com.rkkalyan.app.R;
import com.rkkalyan.app.data.local.sharedpreferences.SharedPreferencesHelper;
import com.rkkalyan.app.databinding.ActivityStarLineGamesBinding;
import com.rkkalyan.app.model.User;
import com.rkkalyan.app.ui.base.BaseActivity;
import com.rkkalyan.app.ui.home.starline.starlinegamedetail.view.StarLineGameDetailActivity;
import com.rkkalyan.app.ui.home.starline.viewmodel.StarLineViewModel;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class StarLineGamesActivity extends BaseActivity<ActivityStarLineGamesBinding> {

    Activity activity = StarLineGamesActivity.this;
    StarLineViewModel viewModel;
    String marketId = "";

    @Inject
    SharedPreferencesHelper sharedPreferencesHelper;

    @Override
    protected ActivityStarLineGamesBinding getViewBinding() {
        return ActivityStarLineGamesBinding.inflate(getLayoutInflater());
    }

    @Override
    protected void initializeViewModel() {
        viewModel = createViewModel(StarLineViewModel.class);

    }

    @Override
    protected void initializeToolBar() {

    }

    @Override
    protected void initializeObject() {
        if (getIntent().getExtras() != null) {
            marketId = getIntent().getExtras().getString("marketId");
        }
    }

    @Override
    protected void addTextChangedListener() {

    }

    @Override
    protected void setOnFocusChangeListener() {

    }

    @Override
    protected void observeViewModel() {
        viewModel.amount(sharedPreferencesHelper.getUserId());
        showProgressDialog();
        Observer<String> userWalletError = new Observer<String>() {
            @Override
            public void onChanged(@Nullable String error) {
                hideProgressDialog();
                if (error == null) {
                    showToast(getString(R.string.something_went_wrong_please_try_again));
                } else {
                    showToast(error);
                }
            }
        };
        viewModel.userWalletError().observe(this, userWalletError);

        final Observer<User> userWalletSuccessObserver = new Observer<User>() {
            @Override
            public void onChanged(User user) {
                hideProgressDialog();
                viewBinding.walletAmount.setText(user.getAmount());
            }
        };
        viewModel.userWalletSuccess().observe(this, userWalletSuccessObserver);
    }

    @Override
    protected void setOnClickListener() {
        viewBinding.backImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        viewBinding.imageView6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(activity, StarLineGameDetailActivity.class);
                intent.putExtra("marketType", "double panna");
                intent.putExtra("marketId", marketId);
                startActivity(intent);
            }
        });
        viewBinding.imageView7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(activity, StarLineGameDetailActivity.class);
                intent.putExtra("marketType", "triple panna");
                intent.putExtra("marketId", marketId);
                startActivity(intent);
            }
        });
        viewBinding.imageView4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(activity, StarLineGameDetailActivity.class);
                intent.putExtra("marketType", "single digit");
                intent.putExtra("marketId", marketId);
                startActivity(intent);
            }
        });
        viewBinding.imageView5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(activity, StarLineGameDetailActivity.class);
                intent.putExtra("marketType", "single panna");
                intent.putExtra("marketId", marketId);
                startActivity(intent);
            }
        });
    }

    @Override
    public void showProgressBar() {

    }

    @Override
    public void hideProgressBar() {

    }

    @Override
    public void showProgressDialog() {

    }

    @Override
    public void hideProgressDialog() {

    }
    @Override
    protected void onResume() {
        super.onResume();
        viewModel.amount(sharedPreferencesHelper.getUserId());
    }
}