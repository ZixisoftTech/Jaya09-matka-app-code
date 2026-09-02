package com.rkkalyan.app.ui.home.fragment.marketrates.view;

import android.view.View;
import android.view.WindowManager;

import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.rkkalyan.app.R;
import com.rkkalyan.app.databinding.ActivityMarketRatesBinding;
import com.rkkalyan.app.model.Home;
import com.rkkalyan.app.ui.base.BaseActivity;
import com.rkkalyan.app.ui.home.fragment.marketrates.adapter.MarketRatesAdapter;
import com.rkkalyan.app.ui.home.fragment.marketrates.viewmodel.RatesViewModel;

import java.util.ArrayList;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class MarketRatesActivity extends BaseActivity<ActivityMarketRatesBinding> {
    MarketRatesAdapter marketRatesAdapter;
    ArrayList<Home> homeArrayList = new ArrayList<>();
    RatesViewModel viewModel;

    String gameType = "";

    @Override
    protected ActivityMarketRatesBinding getViewBinding() {
        return ActivityMarketRatesBinding.inflate(getLayoutInflater());
    }

    @Override
    protected void initializeViewModel() {
        viewModel = createViewModel(RatesViewModel.class);
    }

    @Override
    protected void initializeToolBar() {

    }

    @Override
    protected void initializeObject() {
        if (getIntent().getExtras() != null) {
            gameType = getIntent().getExtras().getString("gameType");
            if (gameType.equalsIgnoreCase("3")) {
                viewBinding.callTextView.setText("Gali Disawar Game Rates");
                viewBinding.toolbarTittle.setText("Gali Disawar Dashboard");
            } else if (gameType.equalsIgnoreCase("2")) {
                viewBinding.callTextView.setText("StarLine Game Rates");
                viewBinding.toolbarTittle.setText("StarLine Dashboard");
            }
        }
        viewBinding.recyclerViewMainRates.setHasFixedSize(true);
        viewBinding.recyclerViewMainRates.setLayoutManager(new LinearLayoutManager(this));
        marketRatesAdapter = new MarketRatesAdapter(this);
        marketRatesAdapter.addArrayList(homeArrayList);
        viewBinding.recyclerViewMainRates.setAdapter(marketRatesAdapter);
    }

    @Override
    protected void addTextChangedListener() {

    }

    @Override
    protected void setOnFocusChangeListener() {

    }

    @Override
    protected void observeViewModel() {
        viewModel.gameRate(gameType);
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

        final Observer<ArrayList<Home>> userSuccessObserver = new Observer<ArrayList<Home>>() {
            @Override
            public void onChanged(ArrayList<Home> arrayList) {
                hideProgressDialog();
                marketRatesAdapter.clearAllItem();
                homeArrayList = arrayList;
                marketRatesAdapter.addArrayList(homeArrayList);
            }
        };
        viewModel.userSuccess().observe(this, userSuccessObserver);
    }

    @Override
    protected void setOnClickListener() {
        viewBinding.backImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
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


}