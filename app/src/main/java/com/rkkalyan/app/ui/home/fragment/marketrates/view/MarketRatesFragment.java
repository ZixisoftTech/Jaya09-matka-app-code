package com.rkkalyan.app.ui.home.fragment.marketrates.view;

import android.view.View;
import android.view.WindowManager;

import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.rkkalyan.app.R;
import com.rkkalyan.app.databinding.FragmentMarketRatesBinding;
import com.rkkalyan.app.model.Home;
import com.rkkalyan.app.ui.base.BaseFragment;
import com.rkkalyan.app.ui.home.fragment.marketrates.adapter.MarketRatesAdapter;
import com.rkkalyan.app.ui.home.fragment.marketrates.viewmodel.RatesViewModel;

import java.util.ArrayList;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class MarketRatesFragment extends BaseFragment<FragmentMarketRatesBinding> {
    MarketRatesAdapter marketRatesAdapter;
    ArrayList<Home> homeArrayList = new ArrayList<>();

    RatesViewModel viewModel;

    @Override
    protected FragmentMarketRatesBinding getViewBinding() {
        return FragmentMarketRatesBinding.inflate(getLayoutInflater());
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
        viewBinding.recyclerViewMainRates.setHasFixedSize(true);
        viewBinding.recyclerViewMainRates.setLayoutManager(new LinearLayoutManager(getContext()));
        marketRatesAdapter = new MarketRatesAdapter(getContext());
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
        viewModel.gameRate("1");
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
            getActivity().getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        }

    }

    @Override
    public void hideProgressDialog() {
        if (viewBinding.progressDialog.pleaseWaitProgressBar.getVisibility() == View.VISIBLE) {
            viewBinding.progressDialog.pleaseWaitProgressBar.setVisibility(View.GONE);
            getActivity().getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        viewModel.gameRate("1");
        showProgressDialog();
    }
}