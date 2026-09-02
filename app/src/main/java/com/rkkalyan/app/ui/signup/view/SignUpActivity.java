package com.rkkalyan.app.ui.signup.view;

import android.content.Intent;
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
import com.rkkalyan.app.customview.PinEntryEditText;
import com.rkkalyan.app.data.local.sharedpreferences.SharedPreferencesHelper;
import com.rkkalyan.app.databinding.ActivitySignUpBinding;
import com.rkkalyan.app.model.User;
import com.rkkalyan.app.ui.base.BaseActivity;
import com.rkkalyan.app.ui.home.view.HomeActivity;
import com.rkkalyan.app.ui.login.view.LoginActivity;
import com.rkkalyan.app.ui.signup.viewmodel.SignUpViewModel;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class SignUpActivity extends BaseActivity<ActivitySignUpBinding> {

    SignUpViewModel viewModel;
    PinEntryEditText pinEntryEditText;
    String mobileNumber = "", registeredOtp = "";

    @Inject
    SharedPreferencesHelper sharedPreferencesHelper;

    @Override
    protected ActivitySignUpBinding getViewBinding() {
        return ActivitySignUpBinding.inflate(getLayoutInflater());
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
                    } else if (phoneValidCode == 2) {
                        viewBinding.mobileNumberTextInputLayout.setError(getString(R.string.login_register_error_phone_number_two));
                    }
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
                    }/* else if (passwordValidCode == 2) {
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

        viewBinding.userNameTextInputLayout.getEditText().addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence text, int i, int i1, int i2) {
                if (text.length() < 1) {
                    viewBinding.userNameTextInputLayout.setErrorEnabled(true);
                    viewBinding.userNameTextInputLayout.setError(getString(R.string.login_error_password_message_one));
                }
                if (text.length() > 0) {
                    viewBinding.userNameTextInputLayout.setError(null);
                    viewBinding.userNameTextInputLayout.setErrorEnabled(false);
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
                hideProgressDialog();   //only 2 things comment to uncomment and remove intent from here
         /*       //showToast(user.getOtp());
                mobileNumber = user.getMobile();
                registeredOtp = user.getOtp();
                //  dialog();
               *//* Intent intent = ActivityUtils.launchActivityWithClearBackStack(SignUpActivity.this, LoginActivity.class);
                startActivity(intent);*//*


                //direct Home signupToHome remove login
                sharedPreferencesHelper.setUserId(user.getId());
                sharedPreferencesHelper.setPhoneNumber(user.getMobile());
                sharedPreferencesHelper.setUserName(user.getName());
                sharedPreferencesHelper.setRemember(true);
                Intent intent = ActivityUtils.launchActivityWithClearBackStack(SignUpActivity.this, HomeActivity.class);
                startActivity(intent);*/
              /*  mobileNumber = user.getMobile();
                registeredOtp = user.getOtp();
                Intent intent = new Intent(SignUpActivity.this, VerifyOtpSignUpActivity.class);
                intent.putExtra(AppConstants.Extras.CUSTOMER_MOBILE_NUMBER, mobileNumber);
                intent.putExtra(AppConstants.Extras.EXTRA_OTP, registeredOtp);
                startActivity(intent);*/
                sharedPreferencesHelper.setUserId(user.getId());
                sharedPreferencesHelper.setPhoneNumber(user.getMobile());
                sharedPreferencesHelper.setUserName(user.getName());
                sharedPreferencesHelper.setRemember(true);
                Intent intent = ActivityUtils.launchActivityWithClearBackStack(SignUpActivity.this, HomeActivity.class);
                startActivity(intent);
            }
        };
        viewModel.userSuccess().observe(this, userSuccessObserver);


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
                showToast(user.getOtp());
            }
        };
        viewModel.userResendOtpSuccess().observe(this, userResendOtpSuccessObserver);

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

        viewBinding.signUpButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String username = viewBinding.userNameTextInputEditText.getText().toString();
                String mobileNumber = viewBinding.mobileNumberTextInputEditText.getText().toString();
                String password = viewBinding.passwordTextInputEditText.getText().toString();
                if (loginRegisterValidation(username, mobileNumber, password)) {
                    viewModel.signUp(username, mobileNumber, password, sharedPreferencesHelper.getFcmToken());
                    showProgressDialog();
                }
            }
        });


        viewBinding.createNewAccountButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(SignUpActivity.this, LoginActivity.class);
                startActivity(intent);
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


    private boolean loginRegisterValidation(String username, String phoneNumber, String password) {
        boolean isValid = true;
        int phoneValidCode = ValidationUtils.isPhoneNumberValid(phoneNumber);
        int passwordValidCode = ValidationUtils.isValidPassword(password);

        if (username.equalsIgnoreCase("")) {
            viewBinding.userNameTextInputLayout.setError("Please Enter Username");
            viewBinding.userNameTextInputLayout.setErrorEnabled(true);
            isValid = false;
        } else {
            viewBinding.userNameTextInputLayout.setError("");
            viewBinding.userNameTextInputLayout.setErrorEnabled(false);
        }
        if (phoneValidCode > 0) {
            if (phoneValidCode == 1) {
                viewBinding.mobileNumberTextInputLayout.setError(getString(R.string.login_register_error_phone_number_one));
                isValid = false;
            } else if (phoneValidCode == 2) {
                viewBinding.mobileNumberTextInputLayout.setError(getString(R.string.login_register_error_phone_number_two));
                isValid = false;
            }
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

}