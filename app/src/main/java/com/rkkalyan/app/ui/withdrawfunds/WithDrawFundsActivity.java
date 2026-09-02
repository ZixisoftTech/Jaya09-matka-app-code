package com.rkkalyan.app.ui.withdrawfunds;

import android.app.DatePickerDialog;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.ArrayAdapter;
import android.widget.DatePicker;

import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.rkkalyan.app.R;
import com.rkkalyan.app.data.local.sharedpreferences.SharedPreferencesHelper;
import com.rkkalyan.app.databinding.ActivityWithDrawFundsBinding;
import com.rkkalyan.app.model.Home;
import com.rkkalyan.app.model.Market;
import com.rkkalyan.app.model.TransactionHistory;
import com.rkkalyan.app.model.User;
import com.rkkalyan.app.ui.base.BaseActivity;
import com.rkkalyan.app.ui.home.fragment.transactionhistory.adapter.TransactionHistoryAdapter;
import com.rkkalyan.app.ui.home.fragment.withdrawfund.viewmodel.WithdrawAmountViewModel;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class WithDrawFundsActivity extends BaseActivity<ActivityWithDrawFundsBinding> {
    WithdrawAmountViewModel viewModel;

    @Inject
    SharedPreferencesHelper sharedPreferencesHelper;
    String main = "";
    int minimumAddFundValue = 0;


    TransactionHistoryAdapter transactionHistoryAdapter;
    ArrayList<TransactionHistory> transactionHistories = new ArrayList<>();
    String date;

    @Override
    protected ActivityWithDrawFundsBinding getViewBinding() {
        return ActivityWithDrawFundsBinding.inflate(getLayoutInflater());
    }

    @Override
    protected void initializeViewModel() {
        viewModel = createViewModel(WithdrawAmountViewModel.class);

    }

    @Override
    protected void initializeToolBar() {

    }

    @Override
    protected void initializeObject() {
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(WithDrawFundsActivity.this, android.R.layout.simple_dropdown_item_1line, YesOrNo);
        viewBinding.integratedSinkAppCompatAutoCompleteTextView.setAdapter(adapter);


        viewBinding.bidHistoryRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        viewBinding.bidHistoryRecyclerView.setHasFixedSize(true);
        transactionHistoryAdapter = new TransactionHistoryAdapter(this);
        transactionHistoryAdapter.addArrayList(transactionHistories);
        viewBinding.bidHistoryRecyclerView.setAdapter(transactionHistoryAdapter);
    }

    @Override
    protected void addTextChangedListener() {

    }

    @Override
    protected void setOnFocusChangeListener() {

    }

    @Override
    protected void observeViewModel() {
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

        final Observer<Market> userSuccessObserver = new Observer<Market>() {
            @Override
            public void onChanged(Market market) {
                hideProgressDialog();
                viewBinding.userNameTextInputEditText2.setText("");
                viewBinding.integratedSinkAppCompatAutoCompleteTextView.setText("");
                viewModel.fundHistory(sharedPreferencesHelper.getUserId(), date, date, "withdrawal");
                showProgressDialog();
                ArrayAdapter<String> adapter = new ArrayAdapter<String>(WithDrawFundsActivity.this, android.R.layout.simple_dropdown_item_1line, YesOrNo);
                viewBinding.integratedSinkAppCompatAutoCompleteTextView.setAdapter(adapter);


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

        viewModel.walletSetting();
        showProgressDialog();
        Observer<String> walletDataError = new Observer<String>() {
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
        viewModel.walletDataError().observe(this, walletDataError);

        final Observer<Home> walletDataSuccessObserver = new Observer<Home>() {
            @Override
            public void onChanged(Home user) {
                hideProgressDialog();
                minimumAddFundValue = user.getMinimumWithdraw();
                viewBinding.withdrawMaterialButton.setText("Withdrawal " + user.getWithdrawStartTime() + " To " + user.getWithdrawEndTime() + " Available");
            }
        };
        viewModel.walletDataSuccess().observe(this, walletDataSuccessObserver);


        Observer<String> transactionError = new Observer<String>() {
            @Override
            public void onChanged(@Nullable String error) {
                hideProgressDialog();
                if (error == null) {
                    // showToast(getString(R.string.something_went_wrong_please_try_again));
                } else {
                    //  showToast(error);
                }
                viewBinding.bidHistoryRecyclerView.setVisibility(View.GONE);
            }
        };
        viewModel.transactionError().observe(this, transactionError);

        final Observer<ArrayList<TransactionHistory>> transactionSuccess = new Observer<ArrayList<TransactionHistory>>() {
            @Override
            public void onChanged(ArrayList<TransactionHistory> histories) {
                hideProgressDialog();
                transactionHistoryAdapter.clearAllItem();
                transactionHistories = histories;
                transactionHistoryAdapter.addArrayList(transactionHistories);
                viewBinding.bidHistoryRecyclerView.setVisibility(View.VISIBLE);
            }
        };
        viewModel.transactionSuccess().observe(this, transactionSuccess);
    }

    @Override
    protected void setOnClickListener() {
        viewBinding.backImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
        viewBinding.updateMaterialButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Log.e("", "minimumAddFundValue== " + minimumAddFundValue);
                String amount = viewBinding.userNameTextInputEditText2.getText().toString();
                int value = 0;
                String upi = viewBinding.integratedSinkAppCompatAutoCompleteTextView.getText().toString();
                if (validation(amount, value, upi)) {
                    viewModel.withdrawAmount(sharedPreferencesHelper.getUserId(), amount, main);
                    showProgressDialog();
                }
            }
        });


        viewBinding.userNameTextInputEditText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                final Calendar c = Calendar.getInstance();
                int year = c.get(Calendar.YEAR);
                int month = c.get(Calendar.MONTH);
                int day = c.get(Calendar.DAY_OF_MONTH);
                DatePickerDialog datePickerDialog = new DatePickerDialog(WithDrawFundsActivity.this, new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year,
                                          int monthOfYear, int dayOfMonth) {
                        if (monthOfYear + 1 < 10) {
                            viewBinding.userNameTextInputEditText.setText(year + "-" + "0" + (monthOfYear + 1) + "-" + dayOfMonth);
                        } else {
                            viewBinding.userNameTextInputEditText.setText(year + "-" + (monthOfYear + 1) + "-" + dayOfMonth);
                        }
                    }
                },
                        year, month, day);
                datePickerDialog.getDatePicker().setMaxDate(System.currentTimeMillis());
                datePickerDialog.show();

            }
        });
        viewBinding.emailTextInputEditText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                final Calendar c = Calendar.getInstance();
                int year = c.get(Calendar.YEAR);
                int month = c.get(Calendar.MONTH);
                int day = c.get(Calendar.DAY_OF_MONTH);
                DatePickerDialog datePickerDialog = new DatePickerDialog(WithDrawFundsActivity.this, new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year,
                                          int monthOfYear, int dayOfMonth) {
                        if (monthOfYear + 1 < 10) {
                            viewBinding.emailTextInputEditText.setText(year + "-" + "0" + (monthOfYear + 1) + "-" + dayOfMonth);
                        } else {
                            viewBinding.emailTextInputEditText.setText(year + "-" + (monthOfYear + 1) + "-" + dayOfMonth);
                        }
                    }
                },
                        year, month, day);
                datePickerDialog.getDatePicker().setMaxDate(System.currentTimeMillis());
                datePickerDialog.show();

            }
        });

        viewBinding.updateMaterialButton2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (viewBinding.userNameTextInputEditText.getText().toString().equalsIgnoreCase("")) {
                    viewBinding.userNameTextInputLayout.setErrorEnabled(true);
                    viewBinding.userNameTextInputLayout.setError("Please Select start Date");
                } else if (viewBinding.emailTextInputEditText.getText().toString().equalsIgnoreCase("")) {
                    viewBinding.emailTextInputLayout.setErrorEnabled(true);
                    viewBinding.emailTextInputLayout.setError("Please Select End Date");
                } else {
                    String startDate = viewBinding.userNameTextInputEditText.getText().toString();
                    String endDate = viewBinding.emailTextInputEditText.getText().toString();
                    viewBinding.emailTextInputLayout.setErrorEnabled(false);
                    viewBinding.emailTextInputLayout.setError("");
                    viewBinding.userNameTextInputLayout.setErrorEnabled(false);
                    viewBinding.userNameTextInputLayout.setError("");
                    viewModel.fundHistory(sharedPreferencesHelper.getUserId(), startDate, endDate, "withdrawal");
                    showProgressDialog();
                }
            }
        });


    }

    private boolean validation(String amount, int value, String upi) {
        boolean isValid = true;
        if (amount.equalsIgnoreCase("")) {
            viewBinding.userNameTextInputLayout2.setErrorEnabled(true);
            viewBinding.userNameTextInputLayout2.setError("Please Enter Withdraw Amount");
            isValid = false;
        } else {
            value = Integer.parseInt(amount);
            viewBinding.userNameTextInputLayout2.setErrorEnabled(false);
            viewBinding.userNameTextInputLayout2.setError("");
        }
        if (value < minimumAddFundValue) {
            isValid = false;
            showSnackBar(viewBinding.fragmentProfile, "Please Enter Withdraw Point More than " + minimumAddFundValue);
        }
        if (upi.equalsIgnoreCase("")) {
            viewBinding.integratedSinkTextInputLayout.setErrorEnabled(true);
            viewBinding.integratedSinkTextInputLayout.setError("Please Select Bank Upi");
            isValid = false;
        } else {
            viewBinding.integratedSinkTextInputLayout.setErrorEnabled(false);
            viewBinding.integratedSinkTextInputLayout.setError("");
            if (upi.equalsIgnoreCase("PayTm")) {
                main = "PayTm Upi";
            } else if (upi.equalsIgnoreCase("GooglePay")) {
                main = "Gpay Upi";
            } else if (upi.equalsIgnoreCase("PhonePe")) {
                main = "PhonePe Upi";
            } else if (upi.equalsIgnoreCase("Bank")) {
                main = "Bank";
            }
        }
        return isValid;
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

    private static final String[] YesOrNo = new String[]{
            "PayTm", "GooglePay", "PhonePe", "Bank"
    };

    @Override
    protected void onResume() {
        super.onResume();
        viewModel.amount(sharedPreferencesHelper.getUserId());
        showProgressDialog();
        viewModel.walletSetting();
        showProgressDialog();


        Calendar calendar;
        SimpleDateFormat dateFormat;
        calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);
        if (month + 1 < 10) {
            dateFormat = new SimpleDateFormat(year + "-" + "0" + (month + 1) + "-" + day);
        } else {
            dateFormat = new SimpleDateFormat(year + "-" + (month + 1) + "-" + day);
        }
        date = dateFormat.format(calendar.getTime());
        viewBinding.userNameTextInputEditText.setText(date);
        viewBinding.emailTextInputEditText.setText(date);
        viewModel.fundHistory(sharedPreferencesHelper.getUserId(), date, date, "withdrawal");
        showProgressDialog();
    }
}