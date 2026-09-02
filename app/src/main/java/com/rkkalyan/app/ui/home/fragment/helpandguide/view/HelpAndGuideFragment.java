package com.rkkalyan.app.ui.home.fragment.helpandguide.view;

import android.text.Html;
import android.view.View;
import android.view.WindowManager;

import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;

import com.rkkalyan.app.R;
import com.rkkalyan.app.databinding.FragmentHelpAndGuideBinding;
import com.rkkalyan.app.model.History;
import com.rkkalyan.app.ui.base.BaseFragment;
import com.rkkalyan.app.ui.home.fragment.paytm.viewmodel.PaymentViewModel;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class HelpAndGuideFragment extends BaseFragment<FragmentHelpAndGuideBinding> {

    PaymentViewModel viewModel;

    @Override
    protected FragmentHelpAndGuideBinding getViewBinding() {
        return FragmentHelpAndGuideBinding.inflate(getLayoutInflater());
    }

    @Override
    protected void initializeViewModel() {
        viewModel = createViewModel(PaymentViewModel.class);
    }

    @Override
    protected void initializeToolBar() {

    }

    @Override
    protected void initializeObject() {

    }

    @Override
    protected void addTextChangedListener() {

    }

    @Override
    protected void setOnFocusChangeListener() {

    }

    @Override
    protected void observeViewModel() {
        viewModel.howToPlay();
        showProgressDialog();
        Observer<String> userOtpError = new Observer<String>() {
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
        viewModel.userOtpError().observe(this, userOtpError);

        final Observer<History> userOtpSuccessObserver = new Observer<History>() {
            @Override
            public void onChanged(History user) {
                hideProgressDialog();
                viewBinding.hiTextView.setText(Html.fromHtml(user.getInstruction()).toString());
            }
        };
        viewModel.userOtpSuccess().observe(this, userOtpSuccessObserver);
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
        viewModel.howToPlay();
        showProgressDialog();
    }
}