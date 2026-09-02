package com.rkkalyan.app.ui.home.fragment.phonepay.view;

import android.view.View;
import android.view.WindowManager;

import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;

import com.rkkalyan.app.R;
import com.rkkalyan.app.data.local.sharedpreferences.SharedPreferencesHelper;
import com.rkkalyan.app.databinding.FragmentPhonepayBinding;
import com.rkkalyan.app.model.History;
import com.rkkalyan.app.model.TransactionHistory;
import com.rkkalyan.app.ui.base.BaseFragment;
import com.rkkalyan.app.ui.home.fragment.paytm.viewmodel.PaymentViewModel;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class PhonePayFragment extends BaseFragment<FragmentPhonepayBinding> {

    PaymentViewModel viewModel;

    NavController navController;
    @Inject
    SharedPreferencesHelper sharedPreferencesHelper;
    @Override
    protected FragmentPhonepayBinding getViewBinding() {
        return FragmentPhonepayBinding.inflate(getLayoutInflater());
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
        navController= Navigation.findNavController(rootView);

    }

    @Override
    protected void addTextChangedListener() {

    }

    @Override
    protected void setOnFocusChangeListener() {

    }

    @Override
    protected void observeViewModel() {
        viewModel.getUpi(sharedPreferencesHelper.getUserId(), "PhonePe Upi");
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

        final Observer<History>userSuccessObserver = new Observer<History>() {
            @Override
            public void onChanged(History histories) {
                hideProgressDialog();
                navController.popBackStack();
            }
        };
        viewModel.userSuccess().observe(this, userSuccessObserver);

        Observer<String> getUpiError = new Observer<String>() {
            @Override
            public void onChanged(@Nullable String error) {
                hideProgressDialog();
                if (error == null) {
                } else {
                }
            }
        };
        viewModel.getUpiError().observe(this, getUpiError);

        final Observer<TransactionHistory> getUpiSuccessObserver = new Observer<TransactionHistory>() {
            @Override
            public void onChanged(TransactionHistory transactionHistory) {
                hideProgressDialog();
                if (!transactionHistory.getUpi_id().equalsIgnoreCase("")) {
                    viewBinding.emailTextInputEditText.setText(transactionHistory.getUpi_id());
                } else {
                    viewBinding.emailTextInputEditText.setText("");
                }
            }
        };
        viewModel.getUpiSuccess().observe(this, getUpiSuccessObserver);
    }

    @Override
    protected void setOnClickListener() {
        viewBinding.updateMaterialButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (viewBinding.emailTextInputEditText.getText().toString().equalsIgnoreCase("")) {
                    viewBinding.emailTextInputLayout.setErrorEnabled(true);
                    viewBinding.emailTextInputLayout.setError("Please Enter phonePe Upi Id");
                } else {
                    viewBinding.emailTextInputLayout.setErrorEnabled(false);
                    viewBinding.emailTextInputLayout.setError("");
                    String upiId = viewBinding.emailTextInputEditText.getText().toString();
                    viewModel.updateUpi(sharedPreferencesHelper.getUserId(), "PhonePe Upi", upiId);
                    showProgressDialog();

                }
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
        viewModel.getUpi(sharedPreferencesHelper.getUserId(), "PhonePe Upi");
        showProgressDialog();
    }
}