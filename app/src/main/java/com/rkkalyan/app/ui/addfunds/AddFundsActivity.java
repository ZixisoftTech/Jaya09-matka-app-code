package com.rkkalyan.app.ui.addfunds;

import android.app.DatePickerDialog;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.DatePicker;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.rkkalyan.app.R;
import com.rkkalyan.app.data.local.sharedpreferences.SharedPreferencesHelper;
import com.rkkalyan.app.databinding.ActivityAddFundsBinding;
import com.rkkalyan.app.model.Home;
import com.rkkalyan.app.model.TransactionHistory;
import com.rkkalyan.app.model.User;
import com.rkkalyan.app.ui.base.BaseActivity;
import com.rkkalyan.app.ui.home.fragment.addfunds.viewmodel.AddFundsViewModel;
import com.rkkalyan.app.ui.home.fragment.transactionhistory.adapter.TransactionHistoryAdapter;
import dev.shreyaspatil.easyupipayment.EasyUpiPayment;
import dev.shreyaspatil.easyupipayment.listener.PaymentStatusListener;
import dev.shreyaspatil.easyupipayment.model.PaymentApp;
import dev.shreyaspatil.easyupipayment.model.TransactionDetails;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class AddFundsActivity extends BaseActivity<ActivityAddFundsBinding> implements PaymentStatusListener {
    String paymentMode = "GooglePay";
    int price = 0;
    AddFundsViewModel viewModel;
    String amount = "";
    @Inject
    SharedPreferencesHelper sharedPreferencesHelper;
    int minimumAddFundValue=0;
    String getTransactionRefId = "";



    TransactionHistoryAdapter transactionHistoryAdapter;
    ArrayList<TransactionHistory> transactionHistories = new ArrayList<>();
    String date;

    @Override
    protected ActivityAddFundsBinding getViewBinding() {
        return ActivityAddFundsBinding.inflate(getLayoutInflater());
    }

    @Override
    protected void initializeViewModel() {
        viewModel = createViewModel(AddFundsViewModel.class);

    }

    @Override
    protected void initializeToolBar() {

    }

    @Override
    protected void initializeObject() {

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

        final Observer<User> userSuccessObserver = new Observer<User>() {
            @Override
            public void onChanged(User user) {
                hideProgressDialog();
                viewBinding.bidDigitTextInputEditText.setText("");
                viewModel.fundHistory(sharedPreferencesHelper.getUserId(), date, date,"fund");
                showProgressDialog();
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

        viewModel.upiSetting();
        showProgressDialog();
        Observer<String> upiDataError = new Observer<String>() {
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
        viewModel.upiDataError().observe(this, upiDataError);

        final Observer<Home> upiDataSuccessObserver = new Observer<Home>() {
            @Override
            public void onChanged(Home user) {
                hideProgressDialog();
                sharedPreferencesHelper.setMerchantId(user.getMerchant_id());
                sharedPreferencesHelper.setMerchantName(user.getMarchant_name());
            }
        };
        viewModel.upiDataSuccess().observe(this, upiDataSuccessObserver);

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
                minimumAddFundValue=user.getMinimumDeposit();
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
                onBackPressed();
            }
        });

        viewBinding.radioButtonGPay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                paymentMode = "GooglePay";
                viewBinding.radioButtonPayTm.setChecked(false);
                viewBinding.radioButtonPhonePay.setChecked(false);
                viewBinding.radioButtonUpi.setChecked(false);

                viewBinding.viewGPay.setBackgroundColor(getResources().getColor(R.color.colorSecondary));
                viewBinding.viewPhonePay.setBackgroundColor(getResources().getColor(R.color.view_color));
                viewBinding.viewPaytm.setBackgroundColor(getResources().getColor(R.color.view_color));
                viewBinding.viewUpi.setBackgroundColor(getResources().getColor(R.color.view_color));

                viewBinding.materialCardViewGPay.setCardBackgroundColor(getResources().getColor(R.color.wallet_color_one));
                viewBinding.materialCardViewPhonePay.setCardBackgroundColor(getResources().getColor(R.color.wallet_color_two));
                viewBinding.materialCardViewPaytm.setCardBackgroundColor(getResources().getColor(R.color.wallet_color_two));
                viewBinding.materialCardViewUpi.setCardBackgroundColor(getResources().getColor(R.color.wallet_color_two));
            }
        });
        viewBinding.radioButtonPayTm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                paymentMode = "PayTm";

                viewBinding.radioButtonGPay.setChecked(false);
                viewBinding.radioButtonPhonePay.setChecked(false);
                viewBinding.radioButtonUpi.setChecked(false);

                viewBinding.viewPaytm.setBackgroundColor(getResources().getColor(R.color.colorSecondary));
                viewBinding.viewGPay.setBackgroundColor(getResources().getColor(R.color.view_color));
                viewBinding.viewPhonePay.setBackgroundColor(getResources().getColor(R.color.view_color));
                viewBinding.viewUpi.setBackgroundColor(getResources().getColor(R.color.view_color));

                viewBinding.materialCardViewPaytm.setCardBackgroundColor(getResources().getColor(R.color.wallet_color_one));
                viewBinding.materialCardViewPhonePay.setCardBackgroundColor(getResources().getColor(R.color.wallet_color_two));
                viewBinding.materialCardViewGPay.setCardBackgroundColor(getResources().getColor(R.color.wallet_color_two));
                viewBinding.materialCardViewUpi.setCardBackgroundColor(getResources().getColor(R.color.wallet_color_two));
            }
        });
        viewBinding.radioButtonPhonePay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                paymentMode = "PhonePe";

                viewBinding.radioButtonPayTm.setChecked(false);
                viewBinding.radioButtonGPay.setChecked(false);
                viewBinding.radioButtonUpi.setChecked(false);

                viewBinding.viewPhonePay.setBackgroundColor(getResources().getColor(R.color.colorSecondary));
                viewBinding.viewGPay.setBackgroundColor(getResources().getColor(R.color.view_color));
                viewBinding.viewPaytm.setBackgroundColor(getResources().getColor(R.color.view_color));
                viewBinding.viewUpi.setBackgroundColor(getResources().getColor(R.color.view_color));

                viewBinding.materialCardViewPhonePay.setCardBackgroundColor(getResources().getColor(R.color.wallet_color_one));
                viewBinding.materialCardViewPaytm.setCardBackgroundColor(getResources().getColor(R.color.wallet_color_two));
                viewBinding.materialCardViewGPay.setCardBackgroundColor(getResources().getColor(R.color.wallet_color_two));
                viewBinding.materialCardViewUpi.setCardBackgroundColor(getResources().getColor(R.color.wallet_color_two));
            }
        });
        viewBinding.radioButtonUpi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                paymentMode = "Upi";
                viewBinding.radioButtonGPay.setChecked(false);
                viewBinding.radioButtonPhonePay.setChecked(false);
                viewBinding.radioButtonPayTm.setChecked(false);

                viewBinding.viewUpi.setBackgroundColor(getResources().getColor(R.color.colorSecondary));
                viewBinding.viewGPay.setBackgroundColor(getResources().getColor(R.color.view_color));
                viewBinding.viewPaytm.setBackgroundColor(getResources().getColor(R.color.view_color));
                viewBinding.viewPhonePay.setBackgroundColor(getResources().getColor(R.color.view_color));

                viewBinding.materialCardViewUpi.setCardBackgroundColor(getResources().getColor(R.color.wallet_color_one));
                viewBinding.materialCardViewPaytm.setCardBackgroundColor(getResources().getColor(R.color.wallet_color_two));
                viewBinding.materialCardViewGPay.setCardBackgroundColor(getResources().getColor(R.color.wallet_color_two));
                viewBinding.materialCardViewPhonePay.setCardBackgroundColor(getResources().getColor(R.color.wallet_color_two));
            }
        });

        viewBinding.updateMaterialButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Log.e("","minimumAddFundValue=== "+minimumAddFundValue);
                amount = viewBinding.bidDigitTextInputEditText.getText().toString();
                if (amount.equalsIgnoreCase("")) {

                } else {
                    price = Integer.parseInt(amount);
                }
                if (amount.equalsIgnoreCase("")) {
                    viewBinding.bidDigitTextInputLayout.setErrorEnabled(true);
                    viewBinding.bidDigitTextInputLayout.setError("Please enter your amount");
                } else if (price < minimumAddFundValue) {
                    viewBinding.bidDigitTextInputLayout.setErrorEnabled(true);
                    viewBinding.bidDigitTextInputLayout.setError("Please enter your amount More than "+minimumAddFundValue);
                } else {
                    try {
                        if (paymentMode.equalsIgnoreCase("GooglePay")) {
//                            final EasyUpiPayment easyUpiPayment = new EasyUpiPayment.Builder(AddFundsActivity.this)
//                                    .with(PaymentApp.GOOGLE_PAY)
//                                    .setPayeeVpa(sharedPreferencesHelper.getMerchantId())
//                                    .setPayeeName(sharedPreferencesHelper.getMerchantName())
//                                    .setTransactionId("TID" + System.currentTimeMillis())
//                                    .setTransactionRefId("TID" + System.currentTimeMillis())
//                                    .setDescription("For Today's Food")
//                                    .setAmount(amount + ".00")
//                                    .build();
//                            easyUpiPayment.startPayment();
//                            easyUpiPayment.setPaymentStatusListener(AddFundsActivity.this);
//                            viewBinding.bidDigitTextInputLayout.setErrorEnabled(false);
//                            viewBinding.bidDigitTextInputLayout.setError("");

                            openUpiApp(
                                    "com.google.android.apps.nbu.paisa.user",
                                    amount + ".00"
                            );
                        } else if (paymentMode.equalsIgnoreCase("PayTm")) {
//                            final EasyUpiPayment easyUpiPayment = new EasyUpiPayment.Builder(AddFundsActivity.this)
//                                    .with(PaymentApp.PAYTM)
//                                    .setPayeeVpa(sharedPreferencesHelper.getMerchantId())
//                                    .setPayeeName(sharedPreferencesHelper.getMerchantName())
//                                    .setTransactionId("TID" + System.currentTimeMillis())
//                                    .setTransactionRefId("TID" + System.currentTimeMillis())
//                                    .setDescription("For Today's Food")
//                                    .setAmount(amount + ".00")
//                                    .build();
//                            easyUpiPayment.startPayment();
//                            easyUpiPayment.setPaymentStatusListener(AddFundsActivity.this);
//                            viewBinding.bidDigitTextInputLayout.setErrorEnabled(false);
//                            viewBinding.bidDigitTextInputLayout.setError("");

                            openUpiApp(
                                    "net.one97.paytm",
                                    amount + ".00"
                            );
                        } else if (paymentMode.equalsIgnoreCase("PhonePe")) {
//                            final EasyUpiPayment easyUpiPayment = new EasyUpiPayment.Builder(AddFundsActivity.this)
//                                    .with(PaymentApp.PHONE_PE)
//                                    .setPayeeVpa(sharedPreferencesHelper.getMerchantId())
//                                    .setPayeeName(sharedPreferencesHelper.getMerchantName())
//                                    .setTransactionId("TID" + System.currentTimeMillis())
//                                    .setTransactionRefId("TID" + System.currentTimeMillis())
//                                    .setDescription("For Today's Food")
//                                    .setAmount(amount + ".00")
//                                    .build();
//                            easyUpiPayment.startPayment();
//                            easyUpiPayment.setPaymentStatusListener(AddFundsActivity.this);
//                            viewBinding.bidDigitTextInputLayout.setErrorEnabled(false);
//                            viewBinding.bidDigitTextInputLayout.setError("");

                            openUpiApp(
                                    "com.phonepe.app",
                                    amount + ".00"
                            );
                        } else if (paymentMode.equalsIgnoreCase("Upi")) {
//                            final EasyUpiPayment easyUpiPayment = new EasyUpiPayment.Builder(AddFundsActivity.this)
//                                    .setPayeeVpa(sharedPreferencesHelper.getMerchantId())
//                                    .setPayeeName(sharedPreferencesHelper.getMerchantName())
//                                    .setTransactionId("TID" + System.currentTimeMillis())
//                                    .setTransactionRefId("TID" + System.currentTimeMillis())
//                                    .setDescription("For Today's Food")
//                                    .setAmount(amount + ".00")
//                                    .build();
//                            easyUpiPayment.startPayment();
//                            easyUpiPayment.setPaymentStatusListener(AddFundsActivity.this);
//                            viewBinding.bidDigitTextInputLayout.setErrorEnabled(false);
//                            viewBinding.bidDigitTextInputLayout.setError("");

                            openUpiApp(
                                    "in.org.npci.upiapp",
                                    amount + ".00"
                            );
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        Toast.makeText(AddFundsActivity.this, e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });


      /*  viewBinding.updateMaterialButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                viewModel.addBalance("300",sharedPreferencesHelper.getUserId(), "aiopsdkfhjkasdfui");
                showProgressDialog();
            }
        });*/


        viewBinding.userNameTextInputEditText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                final Calendar c = Calendar.getInstance();
                int year = c.get(Calendar.YEAR);
                int month = c.get(Calendar.MONTH);
                int day = c.get(Calendar.DAY_OF_MONTH);
                DatePickerDialog datePickerDialog = new DatePickerDialog(AddFundsActivity.this, new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year,
                                          int monthOfYear, int dayOfMonth) {
                        if (monthOfYear+1 < 10) {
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
                DatePickerDialog datePickerDialog = new DatePickerDialog(AddFundsActivity.this, new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year,
                                          int monthOfYear, int dayOfMonth) {
                        if (monthOfYear+1 < 10) {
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
                    viewModel.fundHistory(sharedPreferencesHelper.getUserId(), startDate, endDate,"fund");
                    showProgressDialog();
                }
            }
        });

        viewBinding.upiQR.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String upiId = "maanarmadatrust@oksbi";

                ClipboardManager clipboard =
                        (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);

                ClipData clip = ClipData.newPlainText("UPI ID", upiId);
                clipboard.setPrimaryClip(clip);

                Toast.makeText(
                        AddFundsActivity.this,
                        "UPI ID copied",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });






    }

    private void openUpiApp(String packageName, String amount) {

        String upiId = "maanarmadatrust@oksbi";
        String name = "maanarmadatrust";

        Uri uri = Uri.parse(
                "upi://pay?" +
                        "pa=" + upiId +
                        "&pn=" + Uri.encode(name) +
                        "&am=" + amount +
                        "&cu=INR"
        );

        Intent intent = new Intent(Intent.ACTION_VIEW);
        intent.setData(uri);
        intent.setPackage(packageName);

        try {
            startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(AddFundsActivity.this, "Selected UPI app is not installed", Toast.LENGTH_SHORT).show();
        }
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
        viewModel.upiSetting();
        showProgressDialog();
        viewModel.walletSetting();
        showProgressDialog();
        viewModel.amount(sharedPreferencesHelper.getUserId());
        Log.e("", "OnResumeADDFundsFragment");
        viewBinding.radioButtonPayTm.setChecked(false);
        viewBinding.radioButtonPhonePay.setChecked(false);
        viewBinding.radioButtonUpi.setChecked(false);
        viewBinding.radioButtonGPay.setChecked(true);
        viewBinding.viewGPay.setBackgroundColor(getResources().getColor(R.color.colorSecondary));
        viewBinding.materialCardViewGPay.setCardBackgroundColor(getResources().getColor(R.color.wallet_color_one));




        Calendar calendar;
        SimpleDateFormat dateFormat;
        calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);
        if (month+1 < 10) {
            dateFormat = new SimpleDateFormat(year + "-" + "0" + (month + 1) + "-" + day);
        } else {
            dateFormat = new SimpleDateFormat(year + "-" + (month + 1) + "-" + day);
        }
        date = dateFormat.format(calendar.getTime());
        viewBinding.userNameTextInputEditText.setText(date);
        viewBinding.emailTextInputEditText.setText(date);
        viewModel.fundHistory(sharedPreferencesHelper.getUserId(), date, date,"fund");
        showProgressDialog();

    }

    @Override
    public void onTransactionCompleted(TransactionDetails transactionDetails) {
        Log.d("TransactionDetails", transactionDetails.toString());
        Log.e("TransactionDetails", transactionDetails.getTransactionRefId());
        getTransactionRefId=transactionDetails.getTransactionRefId();
        if (transactionDetails.getTransactionStatus() == dev.shreyaspatil.easyupipayment.model.TransactionStatus.SUCCESS) {
            onTransactionSuccess();
        } else if (transactionDetails.getTransactionStatus() == dev.shreyaspatil.easyupipayment.model.TransactionStatus.SUBMITTED) {
            onTransactionSubmitted();
        } else {
            onTransactionFailed();
        }
    }

    public void onTransactionSuccess() {
        Toast.makeText(AddFundsActivity.this, "Success", Toast.LENGTH_SHORT).show();
        Log.e("TransactionDetails", "Success");
        viewModel.addBalance(amount,sharedPreferencesHelper.getUserId(), getTransactionRefId);
        showProgressDialog();
    }

    public void onTransactionSubmitted() {
        Toast.makeText(AddFundsActivity.this, "Pending | Submitted", Toast.LENGTH_SHORT).show();
        Log.e("TransactionDetails", "Pending");
    }

    public void onTransactionFailed() {
        Toast.makeText(AddFundsActivity.this, "Failed", Toast.LENGTH_SHORT).show();
        Log.e("TransactionDetails", "Failed");
    }

    @Override
    public void onTransactionCancelled() {
        Toast.makeText(AddFundsActivity.this, "Cancelled", Toast.LENGTH_SHORT).show();
        Log.e("TransactionDetails", "Cancelled");
    }

    public void onAppNotFound() {

    }
}