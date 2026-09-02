package com.rkkalyan.app.ui.verifyOtpAfterSignUP.view;

import android.content.Intent;
import android.os.CountDownTimer;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;

import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;

import com.library.utilities.activity.ActivityUtils;
import com.library.utilities.string.StringUtils;
import com.rkkalyan.app.R;
import com.rkkalyan.app.data.local.sharedpreferences.SharedPreferencesHelper;
import com.rkkalyan.app.databinding.ActivityVerifyOtpSignupBinding;
import com.rkkalyan.app.model.User;
import com.rkkalyan.app.ui.AppConstants;
import com.rkkalyan.app.ui.base.BaseActivity;
import com.rkkalyan.app.ui.home.view.HomeActivity;
import com.rkkalyan.app.ui.signup.viewmodel.SignUpViewModel;

import java.text.DecimalFormat;
import java.text.NumberFormat;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class VerifyOtpSignUpActivity extends BaseActivity<ActivityVerifyOtpSignupBinding> {

    SignUpViewModel viewModel;
    @Inject
    SharedPreferencesHelper sharedPreferencesHelper;
    private String inputOTP;
    private String mobileNumber;
    private String extraOtp;
    private CountDownTimer countDownTimerFor1Minute;

    @Override
    protected ActivityVerifyOtpSignupBinding getViewBinding() {
        return ActivityVerifyOtpSignupBinding.inflate(getLayoutInflater());
    }

    @Override
    protected void initializeViewModel() {
        viewModel = createViewModel(SignUpViewModel.class);
    }

    @Override
    protected void initializeToolBar() {

    }

    @Override
    protected void initializeObject() {
        if (getIntent().getExtras() != null) {
            mobileNumber = getIntent().getExtras().getString(AppConstants.Extras.CUSTOMER_MOBILE_NUMBER);
            extraOtp = getIntent().getExtras().getString(AppConstants.Extras.EXTRA_OTP);
            counter1Minute();
        }
       /* if (email != null) {
            viewBinding.emailTextView.setText(email);
        }*/
    }

    @Override
    protected void addTextChangedListener() {
        viewBinding.pinEntryEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                Log.d("mTag", "onTextChanged() called with: s = [" + s + "], start = [" + start + "], before = [" + before + "], count = [" + count + "]");
                inputOTP = s.toString();
                if (verifyButtonValidation(inputOTP)) {
                    viewModel.otpVerify(mobileNumber, inputOTP);
                    showProgressDialog();
                }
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

        final Observer<User> userOtpSuccess = new Observer<User>() {
            @Override
            public void onChanged(User user) {
                hideProgressDialog();
                sharedPreferencesHelper.setUserId(user.getId());
                sharedPreferencesHelper.setPhoneNumber(user.getMobile());
                sharedPreferencesHelper.setUserName(user.getName());
                sharedPreferencesHelper.setRemember(true);
                Intent intent = ActivityUtils.launchActivityWithClearBackStack(VerifyOtpSignUpActivity.this, HomeActivity.class);
                startActivity(intent);
            }
        };
        viewModel.userOtpSuccess().observe(this, userOtpSuccess);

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

        final Observer<User> userResendOtpSuccess = new Observer<User>() {
            @Override
            public void onChanged(User user) {
                hideProgressDialog();
                extraOtp = user.getOtp();
                counter1Minute();
            }
        };
        viewModel.userResendOtpSuccess().observe(this, userResendOtpSuccess);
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

        viewBinding.continueButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                hideKeyboard();
                if (verifyButtonValidation(inputOTP)) {
                    if (mobileNumber != null) {
                        viewModel.otpVerify(mobileNumber, inputOTP);
                        showProgressDialog();
                    }
                }
            }
        });

        viewBinding.reSendCodeLinkOrTimerTextView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (viewBinding.reSendCodeLinkOrTimerTextView.getText() == getString(R.string.register_step_two_link_resend_code)) {
                    viewModel.resendOtp(mobileNumber);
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


    private boolean verifyButtonValidation(String inputOTP) {
        if (StringUtils.isEmpty(inputOTP)) {
            showSnackBar(viewBinding.verifyOtpActivity, getString(R.string.register_step_two_error_otp_one));
            return false;
        } else if (!inputOTP.equals(extraOtp)) {
            showSnackBar(viewBinding.verifyOtpActivity, getString(R.string.register_step_two_error_otp_two));
            return false;
        }
        return true;
    }

    private void counter1Minute() {
        long secondsIn1Minute = 60;

        viewBinding.reSendCodeLinkOrTimerTextView.setText(60 + "s");

        countDownTimerFor1Minute = new CountDownTimer(/*convert second to milliseconds*/1000 * secondsIn1Minute, 1000) {
            public void onTick(long millisUntilFinished) {

                NumberFormat numberFormat = new DecimalFormat("00");
                int seconds = (int) (millisUntilFinished / 1000) % 60;
                int minutes = (int) ((millisUntilFinished / (1000 * 60)) % 60);
                int hours = (int) ((millisUntilFinished / (1000 * 60 * 60)) % 24);

                String hms = numberFormat.format(hours) + ":" + numberFormat.format(minutes) + ":" + numberFormat.format(seconds);
                //System.out.println("===========HMS==========" + hms);


                viewBinding.reSendCodeLinkOrTimerTextView.setText(seconds + "s");
            }

            public void onFinish() {
                System.out.println("=============FINISH==========");
                viewBinding.reSendCodeLinkOrTimerTextView.setText(getString(R.string.register_step_two_link_resend_code));

            }
        };
        countDownTimerFor1Minute.start();
    }

    @Override
    protected void onStop() {
        super.onStop();
        countDownTimerFor1Minute.cancel();
    }
}