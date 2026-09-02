package com.rkkalyan.app.ui.home.fragment.bankDetail;

import android.view.View;
import android.view.WindowManager;

import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;

import com.rkkalyan.app.R;
import com.rkkalyan.app.data.local.sharedpreferences.SharedPreferencesHelper;
import com.rkkalyan.app.databinding.FragmentBankDetailBinding;
import com.rkkalyan.app.model.History;
import com.rkkalyan.app.model.TransactionHistory;
import com.rkkalyan.app.ui.base.BaseFragment;
import com.rkkalyan.app.ui.home.fragment.paytm.viewmodel.PaymentViewModel;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class BankDetailFragment extends BaseFragment<FragmentBankDetailBinding> {
    PaymentViewModel viewModel;
    @Inject
    SharedPreferencesHelper sharedPreferencesHelper;
    NavController navController;

    @Override
    protected FragmentBankDetailBinding getViewBinding() {
        return FragmentBankDetailBinding.inflate(getLayoutInflater());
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
        navController = Navigation.findNavController(rootView);
    }

    @Override
    protected void addTextChangedListener() {

    }

    @Override
    protected void setOnFocusChangeListener() {

    }

    @Override
    protected void observeViewModel() {
        viewModel.getBankDetails(sharedPreferencesHelper.getUserId());
        showProgressDialog();
        Observer<String> addBankDetailError = new Observer<String>() {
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
        viewModel.addBankDetailError().observe(this, addBankDetailError);

        final Observer<History> addBankDetailSuccess = new Observer<History>() {
            @Override
            public void onChanged(History histories) {
                hideProgressDialog();
                navController.popBackStack();
            }
        };
        viewModel.addBankDetailSuccess().observe(this, addBankDetailSuccess);

        Observer<String> getUpiError = new Observer<String>() {
            @Override
            public void onChanged(@Nullable String error) {
                hideProgressDialog();
                if (error == null) {
                } else {
                }
            }
        };
        viewModel.getBankDetailError().observe(this, getUpiError);

        final Observer<TransactionHistory> getUpiSuccessObserver = new Observer<TransactionHistory>() {
            @Override
            public void onChanged(TransactionHistory transactionHistory) {
                hideProgressDialog();
                viewBinding.userNameTextInputEditText.setText(transactionHistory.getCustomer_name());
                viewBinding.bankNameTextInputEditText.setText(transactionHistory.getBank_name());
                viewBinding.bankAccountNumberTextInputEditText.setText(transactionHistory.getBank_account_number());
                viewBinding.ifscCodeTextInputEditText.setText(transactionHistory.getIfsc_code());
                viewBinding.bankAddressTextInputEditText.setText(transactionHistory.getBank_address());

            }
        };
        viewModel.getBankDetailSuccess().observe(this, getUpiSuccessObserver);
    }

    @Override
    protected void setOnClickListener() {
        viewBinding.loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (viewBinding.userNameTextInputEditText.getText().toString().equalsIgnoreCase("")) {
                    viewBinding.userNameTextInputLayout.setErrorEnabled(true);
                    viewBinding.userNameTextInputLayout.setError("Please Enter UserName");
                } else if (viewBinding.bankNameTextInputEditText.getText().toString().equalsIgnoreCase("")) {
                    viewBinding.bankNameTextInputLayout.setErrorEnabled(true);
                    viewBinding.bankNameTextInputLayout.setError("Please Enter Bank Name");
                } else if (viewBinding.bankAccountNumberTextInputEditText.getText().toString().equalsIgnoreCase("")) {
                    viewBinding.bankAccountNumberTextInputLayout.setErrorEnabled(true);
                    viewBinding.bankAccountNumberTextInputLayout.setError("Please Enter Bank Account Number");
                } else if (viewBinding.ifscCodeTextInputEditText.getText().toString().equalsIgnoreCase("")) {
                    viewBinding.ifscCodeTextInputLayout.setErrorEnabled(true);
                    viewBinding.ifscCodeTextInputLayout.setError("Please Enter Bank IFSC Code");
                } else if (viewBinding.bankAddressTextInputEditText.getText().toString().equalsIgnoreCase("")) {
                    viewBinding.bankAddressTextInputLayout.setErrorEnabled(true);
                    viewBinding.bankAddressTextInputLayout.setError("Please Enter Bank Address");
                } else {
                    viewBinding.userNameTextInputLayout.setErrorEnabled(false);
                    viewBinding.userNameTextInputLayout.setError("");
                    viewBinding.bankNameTextInputLayout.setErrorEnabled(false);
                    viewBinding.bankNameTextInputLayout.setError("");
                    viewBinding.bankAccountNumberTextInputLayout.setErrorEnabled(false);
                    viewBinding.bankAccountNumberTextInputLayout.setError("");
                    viewBinding.ifscCodeTextInputLayout.setErrorEnabled(false);
                    viewBinding.ifscCodeTextInputLayout.setError("");
                    viewBinding.bankAddressTextInputLayout.setErrorEnabled(false);
                    viewBinding.bankAddressTextInputLayout.setError("");

                    String userNameTextInputEditText = viewBinding.userNameTextInputEditText.getText().toString();
                    String bankNameTextInputEditText = viewBinding.bankNameTextInputEditText.getText().toString();
                    String bankAccountNumberTextInputEditText = viewBinding.bankAccountNumberTextInputEditText.getText().toString();
                    String ifscCodeTextInputEditText = viewBinding.ifscCodeTextInputEditText.getText().toString();
                    String bankAddressTextInputEditText = viewBinding.bankAddressTextInputEditText.getText().toString();
                    viewModel.addBankDetails(sharedPreferencesHelper.getUserId(), bankNameTextInputEditText,userNameTextInputEditText
                            , bankAccountNumberTextInputEditText, ifscCodeTextInputEditText, bankAddressTextInputEditText
                    );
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
       /* if (getActivity() instanceof HomeActivity) {
            HomeActivity leftNavDrawerActivity = (HomeActivity) getActivity();
            leftNavDrawerActivity.showBottomNavigation();
        }*/
    }
}