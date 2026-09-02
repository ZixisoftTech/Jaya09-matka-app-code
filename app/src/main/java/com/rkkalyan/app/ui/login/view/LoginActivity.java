package com.rkkalyan.app.ui.login.view;

import android.app.Dialog;
import android.content.Intent;
import android.net.Uri;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.button.MaterialButton;
import com.google.firebase.messaging.FirebaseMessaging;
import com.library.utilities.ValidationUtils;
import com.library.utilities.activity.ActivityUtils;
import com.rkkalyan.app.R;
import com.rkkalyan.app.customview.PinEntryEditText;
import com.rkkalyan.app.data.local.sharedpreferences.SharedPreferencesHelper;
import com.rkkalyan.app.databinding.ActivityLoginBinding;
import com.rkkalyan.app.model.Home;
import com.rkkalyan.app.model.User;
import com.rkkalyan.app.ui.base.BaseActivity;
import com.rkkalyan.app.ui.home.view.HomeActivity;
import com.rkkalyan.app.ui.login.viewmodel.LoginViewModel;
import com.rkkalyan.app.ui.signup.view.SignUpActivity;
import dev.shreyaspatil.easyupipayment.listener.PaymentStatusListener;
import dev.shreyaspatil.easyupipayment.model.TransactionDetails;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class LoginActivity extends BaseActivity<ActivityLoginBinding> implements PaymentStatusListener {

    LoginViewModel viewModel;
    @Inject
    SharedPreferencesHelper sharedPreferencesHelper;
    PinEntryEditText pinEntryEditText;
    String mobileNumber = "", registeredOtp = "";
    String whatsAppNumber = "";

    @Override
    protected ActivityLoginBinding getViewBinding() {
        return ActivityLoginBinding.inflate(getLayoutInflater());
    }

    @Override
    protected void initializeViewModel() {
        viewModel = createViewModel(LoginViewModel.class);
    }

    @Override
    protected void initializeToolBar() {

    }

    @Override
    protected void initializeObject() {
        getDeviceToken();

    }

    @Override
    protected void addTextChangedListener() {
        viewBinding.mobileNumberTextInputLayout.getEditText().addTextChangedListener(new TextWatcher() {
            @Override
            public void onTextChanged(CharSequence text, int start, int count, int after) {
                if (text.length() < 1) {
                    viewBinding.mobileNumberTextInputLayout.setErrorEnabled(true);
                    viewBinding.mobileNumberTextInputLayout.setError(getString(R.string.login_register_error_phone_number_one));
                } else if (text.length() > 0) {
                    viewBinding.mobileNumberTextInputLayout.setError(null);
                    viewBinding.mobileNumberTextInputLayout.setErrorEnabled(false);
                }
            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                int phoneValidCode = ValidationUtils.isPhoneNumberValid(viewBinding.mobileNumberTextInputEditText.getText().toString().trim());
                if (phoneValidCode > 0) {
                    if (phoneValidCode == 1) {
                        viewBinding.mobileNumberTextInputLayout.setError(getString(R.string.login_register_error_phone_number_one));
                    } /*else if (phoneValidCode == 2) {
                        viewBinding.mobileNumberTextInputLayout.setError(getString(R.string.login_register_error_phone_number_two));
                    }*/
                }
            }
        });
        viewBinding.passwordTextInputLayout.getEditText().addTextChangedListener(new TextWatcher() {
            @Override
            public void onTextChanged(CharSequence text, int start, int count, int after) {

                if (text.length() < 1) {
                    viewBinding.passwordTextInputLayout.setErrorEnabled(true);
                    viewBinding.passwordTextInputLayout.setError(getString(R.string.login_error_password_message_one));
                }
                if (text.length() > 0) {
                    viewBinding.passwordTextInputLayout.setError(null);
                    viewBinding.passwordTextInputLayout.setErrorEnabled(false);
                }
            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                int passwordValidCode = ValidationUtils.isValidPassword(viewBinding.passwordTextInputEditText.getText().toString());
                if (passwordValidCode > 0) {
                    if (passwordValidCode == 1) {
                        viewBinding.passwordTextInputLayout.setError(getString(R.string.login_error_password_message_one));
                    } /*else if (passwordValidCode == 2) {
                        viewBinding.passwordTextInputLayout.setError(getString(R.string.login_error_password_message_two));
                    } else if (passwordValidCode == 3) {
                        viewBinding.passwordTextInputLayout.setError(getString(R.string.login_error_password_message_three));
                    } else if (passwordValidCode == 4) {
                        viewBinding.passwordTextInputLayout.setError(getString(R.string.login_error_password_message_four));
                    } else if (passwordValidCode == 5) {
                        viewBinding.passwordTextInputLayout.setError(getString(R.string.login_error_password_message_five));
                    } else if (passwordValidCode == 6) {
                        viewBinding.passwordTextInputLayout.setError(getString(R.string.login_error_password_message_six));
                    } else if (passwordValidCode == 7) {
                        viewBinding.passwordTextInputLayout.setError(getString(R.string.login_error_password_message_seven));
                    } else if (passwordValidCode == 8) {
                        viewBinding.passwordTextInputLayout.setError(getString(R.string.login_error_password_message_eight));
                    }*/
                }
            }
        });
    }

    @Override
    protected void setOnFocusChangeListener() {

    }

    @Override
    protected void observeViewModel() {

        Observer<String> getSettingError = new Observer<String>() {
            @Override
            public void onChanged(@Nullable String error) {
                hideProgressDialog();
                if (error == null) {
                    //  showToast(getString(R.string.something_went_wrong_please_try_again));
                } else {
                    //   showToast(error);
                }
            }
        };
        viewModel.getSettingError().observe(this, getSettingError);

        final Observer<Home> getSettingSuccess = new Observer<Home>() {
            @Override
            public void onChanged(Home home) {
                hideProgressDialog();
                whatsAppNumber = home.getContact().getWatsappNo();

            }
        };
        viewModel.getSettingSuccess().observe(this, getSettingSuccess);
        viewModel.getHomePage();


        Observer<String> userError = new Observer<String>() {
            @Override
            public void onChanged(@Nullable String error) {
                hideProgressDialog();
                if (error == null) {
                    showToast(getString(R.string.something_went_wrong_please_try_again));
                } else {
                    showToast(error);
                    if (error.equalsIgnoreCase("Please verify your otp")) {
                        //  dialog();  if user want to reset all things than say ritesh sir to uncomment logic that if user
                        //go and not verify otp and goto login than show error true and mesg Please verify your otp
                    }
                }
            }
        };
        viewModel.userError().observe(this, userError);

        final Observer<User> userSuccessObserver = new Observer<User>() {
            @Override
            public void onChanged(User user) {
                hideProgressDialog();
                sharedPreferencesHelper.setUserId(user.getId());
                sharedPreferencesHelper.setPhoneNumber(user.getMobile());
                sharedPreferencesHelper.setUserName(user.getName());
                sharedPreferencesHelper.setRemember(true);
                Intent intent = ActivityUtils.launchActivityWithClearBackStack(LoginActivity.this, HomeActivity.class);
                startActivity(intent);
            }
        };
        viewModel.userSuccess().observe(this, userSuccessObserver);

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

        final Observer<User> userOtpSuccessObserver = new Observer<User>() {
            @Override
            public void onChanged(User user) {
                hideProgressDialog();
                Intent intent = ActivityUtils.launchActivityWithClearBackStack(LoginActivity.this, HomeActivity.class);
                startActivity(intent);
            }
        };
        viewModel.userOtpSuccess().observe(this, userOtpSuccessObserver);

    }

    @Override
    protected void setOnClickListener() {
        viewBinding.scrollView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            @Override
            public void onGlobalLayout() {
                viewBinding.scrollView.post(new Runnable() {
                    public void run() {
                        viewBinding.scrollView.scrollTo(0, viewBinding.scrollView.getBottom() + viewBinding.scrollView.getScrollY());
                    }
                });
            }
        });

        viewBinding.loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String phoneNumber = viewBinding.mobileNumberTextInputEditText.getText().toString();
                String password = viewBinding.passwordTextInputEditText.getText().toString();
                mobileNumber = phoneNumber;
                if (loginRegisterValidation(phoneNumber, password)) {
                    viewModel.login(phoneNumber, password, sharedPreferencesHelper.getFcmToken());
                    showProgressDialog();
                }

            }
        });
        viewBinding.createNewAccountButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(LoginActivity.this, SignUpActivity.class);
                startActivity(intent);
            }
        });
        viewBinding.forgetTextView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

            /*    Uri uri = Uri.parse("smsto:" + viewBinding.whatsAppTextView.getText().toString().trim());
                Intent i = new Intent(Intent.ACTION_SENDTO, uri);
                i.setPackage("com.whatsapp");
                startActivity(Intent.createChooser(i, ""));*/

              /*  String url = "https://api.whatsapp.com/send?phone=" + whatsAppNumber;
                Intent i = new Intent(Intent.ACTION_VIEW);
                i.setData(Uri.parse(url));
                startActivity(i);*/

                String message = "I forget my password my registered contact number is ";

                String url = "https://api.whatsapp.com/send?phone=" + whatsAppNumber + "&text=" + Uri.encode(message);
                Intent i = new Intent(Intent.ACTION_VIEW);
                i.setData(Uri.parse(url));
                startActivity(i);


            }

              /*  Intent intent = new Intent(LoginActivity.this, ForgetPasswordActivity.class);
                startActivity(intent);*/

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

    private boolean loginRegisterValidation(String phoneNumber, String password) {
        boolean isValid = true;
        int phoneValidCode = ValidationUtils.isPhoneNumberValid(phoneNumber);
        int passwordValidCode = ValidationUtils.isValidPassword(password);

        if (phoneValidCode > 0) {
            if (phoneValidCode == 1) {
                viewBinding.mobileNumberTextInputLayout.setError(getString(R.string.login_register_error_phone_number_one));
                isValid = false;
            }/* else if (phoneValidCode == 2) {
                viewBinding.mobileNumberTextInputLayout.setError(getString(R.string.login_register_error_phone_number_two));
                isValid = false;
            }*/
        }
        if (passwordValidCode > 0) {
            if (passwordValidCode == 1) {
                viewBinding.passwordTextInputLayout.setError(getString(R.string.login_error_password_message_one));
                isValid = false;
            } /*else if (passwordValidCode == 2) {
                viewBinding.passwordTextInputLayout.setError(getString(R.string.login_error_password_message_two));
                isValid = false;
            } else if (passwordValidCode == 3) {
                viewBinding.passwordTextInputLayout.setError(getString(R.string.login_error_password_message_three));
                isValid = false;
            } else if (passwordValidCode == 4) {
                viewBinding.passwordTextInputLayout.setError(getString(R.string.login_error_password_message_four));
                isValid = false;
            } else if (passwordValidCode == 5) {
                viewBinding.passwordTextInputLayout.setError(getString(R.string.login_error_password_message_five));
                isValid = false;
            } else if (passwordValidCode == 6) {
                viewBinding.passwordTextInputLayout.setError(getString(R.string.login_error_password_message_six));
                isValid = false;
            } else if (passwordValidCode == 7) {
                viewBinding.passwordTextInputLayout.setError(getString(R.string.login_error_password_message_seven));
                isValid = false;
            } else if (passwordValidCode == 8) {
                viewBinding.passwordTextInputLayout.setError(getString(R.string.login_error_password_message_eight));
                isValid = false;
            }*/
        } else {
            viewBinding.passwordTextInputLayout.setError(null);
            viewBinding.passwordTextInputLayout.setErrorEnabled(false);
        }
        return isValid;
    }

    public void dialog() {
        Dialog dialog = new Dialog(LoginActivity.this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setCancelable(false);
        dialog.setContentView(R.layout.dialog_otp);
        dialog.getWindow().setBackgroundDrawableResource(R.drawable.curve_otp_background);
        MaterialButton materialButton = dialog.findViewById(R.id.verifyMobileNumberButton);
        MaterialButton resendTextView = dialog.findViewById(R.id.reSendCodeLinkTextView);
        pinEntryEditText = dialog.findViewById(R.id.pinEntryEditText);
        materialButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String otp = pinEntryEditText.getText().toString();
                if (otp.equalsIgnoreCase("")) {
                    pinEntryEditText.setError("Please Enter Otp");
                } else {
                    viewModel.otpVerify(mobileNumber, otp);
                    showProgressDialog();
                }
            }
        });

        resendTextView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                viewModel.resendOtp(mobileNumber);
                showProgressDialog();
            }
        });
        pinEntryEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence text, int i, int i1, int i2) {
                String otpType = text.toString();
                if (registeredOtp.equalsIgnoreCase(otpType)) {
                    viewModel.otpVerify(mobileNumber, otpType);
                    showProgressDialog();
                }
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });
        dialog.show();
    }

    @Override
    public void onTransactionCompleted(TransactionDetails transactionDetails) {
        Log.d("TransactionDetails", transactionDetails.toString());
    }

    public void onTransactionSuccess() {
        Toast.makeText(this, "Success", Toast.LENGTH_SHORT).show();
    }

    public void onTransactionSubmitted() {
        Toast.makeText(this, "Pending | Submitted", Toast.LENGTH_SHORT).show();
    }

    public void onTransactionFailed() {
        Toast.makeText(this, "Failed", Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onTransactionCancelled() {
        Toast.makeText(this, "Cancelled", Toast.LENGTH_SHORT).show();

    }

    public void onAppNotFound() {

    }

    private void getDeviceToken() {
        FirebaseMessaging.getInstance().subscribeToTopic("weather")
                .addOnCompleteListener(new OnCompleteListener<Void>() {
                    @Override
                    public void onComplete(@NonNull Task<Void> task) {
                        String msg = "Succcess";
                        if (!task.isSuccessful()) {
                            msg = "Failed";
                        }
                        //  Toast.makeText(SplashActivity.this, msg, Toast.LENGTH_SHORT).show();
                    }
                });

        //For Registration Token
        FirebaseMessaging.getInstance().getToken()
                .addOnCompleteListener(new OnCompleteListener<String>() {
                    @Override
                    public void onComplete(@NonNull Task<String> task) {
                        if (!task.isSuccessful()) {
                            Log.w("TAG", "Fetching FCM registration token failed", task.getException());
                            return;
                        }
                        // Get new FCM registration token
                        //  fcmToken = task.getResult();
                        sharedPreferencesHelper.setFcmToken(task.getResult());
                        // fcmToken=token;
                        // Log.e("==TAGToken==", token);
                        Log.e("token////", "" + sharedPreferencesHelper.getFcmToken());

                    }
                });
    }

}