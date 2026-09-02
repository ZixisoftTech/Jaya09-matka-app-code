package com.rkkalyan.app.ui.forgetPassword;

import android.content.Intent;
import android.os.CountDownTimer;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;

import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;

import com.library.utilities.ValidationUtils;
import com.library.utilities.activity.ActivityUtils;
import com.rkkalyan.app.R;
import com.rkkalyan.app.data.local.sharedpreferences.SharedPreferencesHelper;
import com.rkkalyan.app.databinding.ActivityForgetPasswordBinding;
import com.rkkalyan.app.model.User;
import com.rkkalyan.app.ui.base.BaseActivity;
import com.rkkalyan.app.ui.home.view.HomeActivity;
import com.rkkalyan.app.ui.login.viewmodel.LoginViewModel;
import com.rkkalyan.app.ui.signup.view.SignUpActivity;

import java.text.DecimalFormat;
import java.text.NumberFormat;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class ForgetPasswordActivity extends BaseActivity<ActivityForgetPasswordBinding> {

    LoginViewModel viewModel;
    @Inject
    SharedPreferencesHelper sharedPreferencesHelper;
    String registeredOtp = "";
    private CountDownTimer countDownTimerFor1Minute;
    private String newPassword;
    private String reEnterNewPassword;

    @Override
    protected ActivityForgetPasswordBinding getViewBinding() {
        return ActivityForgetPasswordBinding.inflate(getLayoutInflater());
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
        long secondsIn1Minute = 30;
        countDownTimerFor1Minute = new CountDownTimer(/*convert second to milliseconds*/1000 * secondsIn1Minute, 1000) {
            public void onTick(long millisUntilFinished) {

                NumberFormat numberFormat = new DecimalFormat("00");
                int seconds = (int) (millisUntilFinished / 1000) % 60;
                int minutes = (int) ((millisUntilFinished / (1000 * 60)) % 60);
                int hours = (int) ((millisUntilFinished / (1000 * 60 * 60)) % 24);

                String hms = numberFormat.format(hours) + ":" + numberFormat.format(minutes) + ":" + numberFormat.format(seconds);
                //System.out.println("===========HMS==========" + hms);


                viewBinding.reSendCodeLinkOrTimerTextView.setText(seconds + "s");
                viewBinding.reSendCodeMessageTextView.setText(getString(R.string.register_step_two_label_resend_code_in));
            }

            public void onFinish() {
                System.out.println("=============FINISH==========");
                viewBinding.reSendCodeLinkOrTimerTextView.setText(getString(R.string.register_step_two_link_resend_code));
                viewBinding.reSendCodeMessageTextView.setText(getString(R.string.register_step_two_label_did_not_get_the_code));

            }
        };

    }

    @Override
    protected void addTextChangedListener() {
        viewBinding.pinEntryEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence text, int i, int i1, int i2) {
                String otpType = text.toString();
                if (registeredOtp.equalsIgnoreCase(otpType)) {
                    viewModel.otpVerify(viewBinding.mobileNumberTextInputEditText.getText().toString().trim(), otpType);
                    showProgressDialog();
                }/*else{
                    showToast("Please Enter Correct OTP");
                }*/
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });


    }

    @Override
    protected void setOnFocusChangeListener() {
    }

    @Override
    protected void observeViewModel() {
        Observer<String> forgetPasswordError = new Observer<String>() {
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
        viewModel.forgetPasswordError().observe(this, forgetPasswordError);

        final Observer<User> forgetPasswordSuccess = new Observer<User>() {
            @Override
            public void onChanged(User user) {
                hideProgressDialog();
                counter1Minute();
                registeredOtp = user.getOtp();
                viewBinding.pinEntryEditText.setVisibility(View.VISIBLE);
                viewBinding.reSendCodeLinearLayout.setVisibility(View.VISIBLE);
                viewBinding.getOtpButton.setVisibility(View.GONE);
            }
        };
        viewModel.forgetPasswordSuccess().observe(this, forgetPasswordSuccess);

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
                viewBinding.contentMaterialCardView2.setVisibility(View.VISIBLE);
                viewBinding.continueButton.setVisibility(View.VISIBLE);
                viewBinding.pinEntryEditText.setVisibility(View.GONE);
                viewBinding.reSendCodeLinearLayout.setVisibility(View.GONE);
                viewBinding.mobileNumberTextInputLayout.setVisibility(View.GONE);
            }
        };
        viewModel.userOtpSuccess().observe(this, userOtpSuccessObserver);

        Observer<String> userResendOtpError = new Observer<String>() {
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
        viewModel.userResendOtpError().observe(this, userResendOtpError);

        final Observer<User> userResendOtpSuccessObserver = new Observer<User>() {
            @Override
            public void onChanged(User user) {
                hideProgressDialog();
                registeredOtp = user.getOtp();
                counter1Minute();
            }
        };
        viewModel.userResendOtpSuccess().observe(this, userResendOtpSuccessObserver);

        Observer<String> changePasswordError = new Observer<String>() {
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
        viewModel.changePasswordError().observe(this, changePasswordError);

        final Observer<User> changePasswordSuccess = new Observer<User>() {
            @Override
            public void onChanged(User user) {
                hideProgressDialog();
                sharedPreferencesHelper.setUserId(user.getId());
                sharedPreferencesHelper.setPhoneNumber(user.getMobile());
                sharedPreferencesHelper.setUserName(user.getName());
                sharedPreferencesHelper.setRemember(true);
                openLoginActivity();
            }
        };
        viewModel.changePasswordSuccess().observe(this, changePasswordSuccess);
    }

    @Override
    protected void setOnClickListener() {
        viewBinding.backImageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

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

        viewBinding.getOtpButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int phoneValidCode = ValidationUtils.isPhoneNumberValid(viewBinding.mobileNumberTextInputEditText.getText().toString().trim());
                if (phoneValidCode > 0) {
                    if (phoneValidCode == 1) {
                        viewBinding.mobileNumberTextInputLayout.setError(getString(R.string.phone_number_message_one));
                    } else if (phoneValidCode == 2) {
                        viewBinding.mobileNumberTextInputLayout.setError(getString(R.string.phone_number_message_two));
                    }
                } else {
                    viewBinding.mobileNumberTextInputLayout.setError(null);
                    viewBinding.mobileNumberTextInputLayout.setErrorEnabled(false);

                    viewModel.forgotPassword(viewBinding.mobileNumberTextInputEditText.getText().toString().trim());
                    showProgressDialog();
                }
            }
        });

        viewBinding.createNewAccountButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(ForgetPasswordActivity.this, SignUpActivity.class);
                startActivity(intent);
            }
        });


        viewBinding.reSendCodeLinkOrTimerTextView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (viewBinding.reSendCodeLinkOrTimerTextView.getText() == getString(R.string.register_step_two_link_resend_code)) {
                    viewModel.resendOtp(viewBinding.mobileNumberTextInputEditText.getText().toString().trim());
                    showProgressDialog();
                }
            }
        });

        viewBinding.continueButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                changePassword();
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


    private void counter1Minute() {

        viewBinding.reSendCodeLinkOrTimerTextView.setText(30 + "s");
        viewBinding.reSendCodeMessageTextView.setText(getString(R.string.register_step_two_label_resend_code_in));

        countDownTimerFor1Minute.start();
    }

    @Override
    protected void onStop() {
        super.onStop();
        countDownTimerFor1Minute.cancel();
    }

    private void openLoginActivity() {
        Intent intent = ActivityUtils.launchActivityWithClearBackStack(ForgetPasswordActivity.this, HomeActivity.class);
        startActivity(intent);
    }


    private void changePassword() {
        newPassword = viewBinding.newPasswordTextInputEditText.getText().toString();
        reEnterNewPassword = viewBinding.reEnterNewPasswordTextInputEditText.getText().toString();
        if (changePasswordButtonValidation(newPassword, reEnterNewPassword)) {
            showProgressDialog();
            viewModel.resetPassword(viewBinding.mobileNumberTextInputEditText.getText().toString().trim(), newPassword, reEnterNewPassword);
        }
    }

    private boolean changePasswordButtonValidation(String newPassword, String reEnterNewPassword) {
        if (newPassword.equalsIgnoreCase("")) {
            viewBinding.newPasswordTextInputLayout.setError(getString(R.string.password_message_one));
            return false;
        } else if (reEnterNewPassword.equalsIgnoreCase("")) {
            viewBinding.reEnterNewPasswordTextInputLayout.setError(getString(R.string.password_message_one));
            return false;
        } else if (!viewBinding.newPasswordTextInputEditText.getText().toString().trim().equalsIgnoreCase(viewBinding.reEnterNewPasswordTextInputEditText.getText().toString().trim())) {
            viewBinding.reEnterNewPasswordTextInputLayout.setError("Password And Confirm Password does not match");
            return false;
        }
        return true;
    }

}