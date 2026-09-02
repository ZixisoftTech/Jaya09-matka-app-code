package com.rkkalyan.app.ui.home.fragment.choosemarket.view;

import android.app.Activity;
import android.content.Intent;
import android.view.View;

import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;

import com.library.utilities.activity.ActivityUtils;
import com.rkkalyan.app.R;
import com.rkkalyan.app.data.local.sharedpreferences.SharedPreferencesHelper;
import com.rkkalyan.app.databinding.ActivityChooseMarketBinding;
import com.rkkalyan.app.model.User;
import com.rkkalyan.app.ui.AppConstants;
import com.rkkalyan.app.ui.base.BaseActivity;
import com.rkkalyan.app.ui.home.fragment.choosemarket.doubledigit.view.DoubleDigitActivity;
import com.rkkalyan.app.ui.home.fragment.choosemarket.doublepanna.view.DoublePanaActivity;
import com.rkkalyan.app.ui.home.fragment.choosemarket.fullsangam.view.FullSanGamActivity;
import com.rkkalyan.app.ui.home.fragment.choosemarket.halfsangam.view.HalfSanGamActivity;
import com.rkkalyan.app.ui.home.fragment.choosemarket.singledigit.view.SingleDigitActivity;
import com.rkkalyan.app.ui.home.fragment.choosemarket.singlepanna.view.SinglePanaActivity;
import com.rkkalyan.app.ui.home.fragment.choosemarket.triplepanna.view.TriplePanaActivity;
import com.rkkalyan.app.ui.home.fragment.choosemarket.viewmodel.ChooseMarketViewModel;
import com.rkkalyan.app.ui.home.view.HomeActivity;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class ChooseMarketActivity extends BaseActivity<ActivityChooseMarketBinding> {
    ChooseMarketViewModel viewModel;
    Activity activity = ChooseMarketActivity.this;
    String radioSession = "";

    @Inject
    SharedPreferencesHelper sharedPreferencesHelper;

    @Override
    protected ActivityChooseMarketBinding getViewBinding() {
        return ActivityChooseMarketBinding.inflate(getLayoutInflater());
    }

    @Override
    protected void initializeViewModel() {
        viewModel = createViewModel(ChooseMarketViewModel.class);
    }

    @Override
    protected void initializeToolBar() {

    }

    @Override
    protected void initializeObject() {
        if (getIntent().getExtras() != null) {
            radioSession = getIntent().getExtras().getString(AppConstants.Extras.RADIO_SESSION);
        }
        if (radioSession.equalsIgnoreCase("!close")) {
            viewBinding.imageView2.setVisibility(View.GONE);
            viewBinding.imageView6.setVisibility(View.GONE);
            viewBinding.imageView7.setVisibility(View.GONE);
        } else {
            viewBinding.imageView2.setVisibility(View.VISIBLE);
            viewBinding.imageView6.setVisibility(View.VISIBLE);
            viewBinding.imageView7.setVisibility(View.VISIBLE);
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
                Intent intent = ActivityUtils.launchActivityWithClearBackStack(activity, HomeActivity.class);
                startActivity(intent);
            }
        });


        viewBinding.imageView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(activity, DoubleDigitActivity.class);
                startActivity(intent);
            }
        });
        viewBinding.imageView1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(activity, SingleDigitActivity.class);
                startActivity(intent);
            }
        });
        viewBinding.imageView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(activity, SinglePanaActivity.class);
                startActivity(intent);
            }
        });
        viewBinding.imageView4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(activity, DoublePanaActivity.class);
                startActivity(intent);
            }
        });
        viewBinding.imageView5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(activity, TriplePanaActivity.class);
                startActivity(intent);
            }
        });
        viewBinding.imageView6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(activity, HalfSanGamActivity.class);
                startActivity(intent);
            }
        });
        viewBinding.imageView7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(activity, FullSanGamActivity.class);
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

    @Override
    public void onBackPressed() {
        simulateBackButtonPress();
    }

    private void simulateBackButtonPress() {
        /*  back button of android mobile not working by below line
        KeyEvent event = new KeyEvent(KeyEvent.ACTION_DOWN, KeyEvent.KEYCODE_BACK);
        dispatchKeyEvent(event);*/
        Intent intent = ActivityUtils.launchActivityWithClearBackStack(activity, HomeActivity.class);
        startActivity(intent);
    }

}