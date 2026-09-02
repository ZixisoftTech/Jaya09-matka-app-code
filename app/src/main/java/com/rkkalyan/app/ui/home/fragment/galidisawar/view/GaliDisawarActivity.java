package com.rkkalyan.app.ui.home.fragment.galidisawar.view;

import android.app.Dialog;
import android.content.Intent;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;

import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.library.adapter.recyclerview.listener.OnRecyclerViewItemChildClick;
import com.rkkalyan.app.R;
import com.rkkalyan.app.data.local.sharedpreferences.SharedPreferencesHelper;
import com.rkkalyan.app.databinding.ActivityGaliDisawarBinding;
import com.rkkalyan.app.model.StarLine;
import com.rkkalyan.app.model.User;
import com.rkkalyan.app.ui.AppConstants;
import com.rkkalyan.app.ui.base.BaseActivity;
import com.rkkalyan.app.ui.home.fragment.galidisawar.adapter.GaliDisawarRecyclerViewAdapter;
import com.rkkalyan.app.ui.home.fragment.galidisawar.galidisawargames.view.GaliDisawarGamesActivity;
import com.rkkalyan.app.ui.home.fragment.marketrates.view.MarketRatesActivity;
import com.rkkalyan.app.ui.home.starline.history.view.WinHistoryStarLineActivity;
import com.rkkalyan.app.ui.home.starline.viewmodel.StarLineViewModel;

import java.util.ArrayList;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class GaliDisawarActivity extends BaseActivity<ActivityGaliDisawarBinding> {
    StarLineViewModel viewModel;

    GaliDisawarRecyclerViewAdapter starLineRecyclerViewAdapter;
    ArrayList<StarLine> starLineArrayList = new ArrayList<>();
    private boolean stop = true;
    private Handler handler;
    private Runnable runnable;

    @Inject
    SharedPreferencesHelper sharedPreferencesHelper;
    Dialog dialog;

    @Override
    protected ActivityGaliDisawarBinding getViewBinding() {
        return ActivityGaliDisawarBinding.inflate(getLayoutInflater());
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
        viewBinding.homeRecyclerView.setHasFixedSize(true);
        viewBinding.homeRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        starLineRecyclerViewAdapter = new GaliDisawarRecyclerViewAdapter(this);
        starLineRecyclerViewAdapter.addArrayList(starLineArrayList);
        viewBinding.homeRecyclerView.setAdapter(starLineRecyclerViewAdapter);

        dialog = new Dialog(GaliDisawarActivity.this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setCancelable(true);
        dialog.setContentView(R.layout.dialog_market_close);
        dialog.getWindow().setBackgroundDrawableResource(R.drawable.curve_otp_background);
    }

    @Override
    protected void addTextChangedListener() {

    }

    @Override
    protected void setOnFocusChangeListener() {

    }

    @Override
    protected void observeViewModel() {
        viewModel.getGames("2");
        showProgressDialog();
        Observer<String> userError = new Observer<String>() {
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
        viewModel.userError().observe(this, userError);

        final Observer<ArrayList<StarLine>> userSuccessObserver = new Observer<ArrayList<StarLine>>() {
            @Override
            public void onChanged(ArrayList<StarLine> starLineArrayLists) {
                hideProgressDialog();
                starLineRecyclerViewAdapter.clearAllItem();
                starLineArrayList = starLineArrayLists;
                starLineRecyclerViewAdapter.addArrayList(starLineArrayLists);
            }
        };
        viewModel.userSuccess().observe(this, userSuccessObserver);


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

        starLineRecyclerViewAdapter.setOnRecyclerViewItemChildClick(new OnRecyclerViewItemChildClick<StarLine>() {
            @Override
            public void OnItemChildClick(View viewChild, StarLine market, int position) {
                switch (viewChild.getId()) {
                    case R.id.videoImageView:
                        Log.e("", "market" + market.getEndTime());
                        if (market.getStatus() != 0) {
                            sharedPreferencesHelper.setGameDate(market.getCurrentDay());
                            Intent intent = new Intent(GaliDisawarActivity.this, GaliDisawarGamesActivity.class);
                            intent.putExtra("marketId", market.getId());
                            startActivity(intent);
                        } else {
                            dialog();
                        }
                        break;
                    default:
                        break;

                }
            }
        });

        viewBinding.firstAttachmentButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(GaliDisawarActivity.this, WinHistoryStarLineActivity.class);
                intent.putExtra("History", "BidHistoryGaliDisawar");
                startActivity(intent);
            }
        });
        viewBinding.secondAttachmentButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(GaliDisawarActivity.this, WinHistoryStarLineActivity.class);
                intent.putExtra("History", "WinHistoryGaliDisawar");
                startActivity(intent);
            }
        });


        viewBinding.gameRatesButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(GaliDisawarActivity.this, MarketRatesActivity.class);
                intent.putExtra("gameType","3");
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
        if (viewBinding.progressDialog.pleaseWaitProgressBar.getVisibility() == View.GONE) {
            viewBinding.progressDialog.pleaseWaitProgressBar.setVisibility(View.VISIBLE);
            getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        }

    }

    @Override
    public void hideProgressDialog() {
        if (viewBinding.progressDialog.pleaseWaitProgressBar.getVisibility() == View.VISIBLE) {
            viewBinding.progressDialog.pleaseWaitProgressBar.setVisibility(View.GONE);
            getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        viewModel.amount(sharedPreferencesHelper.getUserId());
        stop = true;
        call(AppConstants.Delay.API_CALL);
    }

    @Override
    public void onPause() {
        super.onPause();
        stopHandler();
    }

    public void call(long delayMillis) {
        showProgressDialog();
        viewModel.getGames("2");

        handler = new Handler();
        runnable = new Runnable() {
            @Override
            public void run() {
                if (stop) {
                    viewModel.getGames("2");
                    if (handler != null) {
                        handler.postDelayed(this, delayMillis);
                    }
                }
            }
        };
        handler.postDelayed(runnable, delayMillis);
    }

    private void stopHandler() {
        stop = false;
        if (handler != null) {
            handler.removeCallbacks(runnable);
        }
    }

    public void dialog() {
        Button imageView1 = dialog.findViewById(R.id.imageView1);

        imageView1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dialog.dismiss();

            }
        });

        dialog.show();
    }

}