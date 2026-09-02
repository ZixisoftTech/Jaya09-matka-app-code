package com.rkkalyan.app.ui.home.fragment.changepassword.view;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.WindowManager;

import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;

import com.library.utilities.ValidationUtils;
import com.rkkalyan.app.R;
import com.rkkalyan.app.data.local.sharedpreferences.SharedPreferencesHelper;
import com.rkkalyan.app.databinding.FragmentChangePasswordBinding;
import com.rkkalyan.app.model.User;
import com.rkkalyan.app.ui.base.BaseFragment;
import com.rkkalyan.app.ui.home.fragment.changepassword.viewmodel.ChangePasswordViewModel;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class ChangePasswordFragment extends BaseFragment<FragmentChangePasswordBinding> {
    ChangePasswordViewModel viewModel;

    NavController navController;
    @Inject
    SharedPreferencesHelper sharedPreferencesHelper;

    @Override
    protected FragmentChangePasswordBinding getViewBinding() {
        return FragmentChangePasswordBinding.inflate(getLayoutInflater());
    }

    @Override
    protected void initializeViewModel() {
        viewModel = createViewModel(ChangePasswordViewModel.class);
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
        viewBinding.newPasswordTextInputLayout.getEditText().addTextChangedListener(new TextWatcher() {
            @Override
            public void onTextChanged(CharSequence text, int start, int count, int after) {

                if (text.length() < 1) {
                    viewBinding.newPasswordTextInputLayout.setErrorEnabled(true);
                    viewBinding.newPasswordTextInputLayout.setError(getString(R.string.password_message_one));
                }
                if (text.length() > 0) {
                    viewBinding.newPasswordTextInputLayout.setError(null);
                    viewBinding.newPasswordTextInputLayout.setErrorEnabled(false);
                }
            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                // TODO Auto-generated method stub
            }

            @Override
            public void afterTextChanged(Editable s) {
                int passwordValidCode = ValidationUtils.isValidPassword(viewBinding.emailTextInputEditText.getText().toString());
                if (passwordValidCode > 0) {
                    if (passwordValidCode == 1) {
                        viewBinding.newPasswordTextInputLayout.setError(getString(R.string.password_message_one));
                    }
                    if (passwordValidCode == 2) {
                        viewBinding.newPasswordTextInputLayout.setError(getString(R.string.password_message_two));
                    }
                    if (passwordValidCode == 3) {
                        viewBinding.newPasswordTextInputLayout.setError(getString(R.string.password_message_three));
                    }
                }
            }
        });
        viewBinding.userNameTextInputLayout.getEditText().addTextChangedListener(new TextWatcher() {
            @Override
            public void onTextChanged(CharSequence text, int start, int count, int after) {
                if (text.length() < 1) {
                    viewBinding.userNameTextInputLayout.setErrorEnabled(true);
                    viewBinding.userNameTextInputLayout.setError(getString(R.string.password_message_one));
                }
                if (text.length() > 0) {
                    viewBinding.userNameTextInputLayout.setError(null);
                    viewBinding.userNameTextInputLayout.setErrorEnabled(false);
                }
            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                // TODO Auto-generated method stub
            }

            @Override
            public void afterTextChanged(Editable s) {
                int passwordValidCode = ValidationUtils.isValidPassword(viewBinding.userNameTextInputEditText.getText().toString());
                if (passwordValidCode > 0) {
                    if (passwordValidCode == 1) {
                        viewBinding.userNameTextInputLayout.setError(getString(R.string.password_message_one));
                    }
                    if (passwordValidCode == 2) {
                        viewBinding.userNameTextInputLayout.setError(getString(R.string.password_message_two));
                    }
                    if (passwordValidCode == 3) {
                        viewBinding.userNameTextInputLayout.setError(getString(R.string.password_message_three));
                    }
                }
            }
        });

        viewBinding.reEnterNewPasswordTextInputLayout.getEditText().addTextChangedListener(new TextWatcher() {
            @Override
            public void onTextChanged(CharSequence text, int start, int count, int after) {

                if (text.length() < 1) {
                    viewBinding.reEnterNewPasswordTextInputLayout.setErrorEnabled(true);
                    viewBinding.reEnterNewPasswordTextInputLayout.setError(getString(R.string.confirm_password_message_one));
                }
                if (text.length() > 0) {
                    viewBinding.reEnterNewPasswordTextInputLayout.setError(null);
                    viewBinding.reEnterNewPasswordTextInputLayout.setErrorEnabled(false);
                }
            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                // TODO Auto-generated method stub
            }

            @Override
            public void afterTextChanged(Editable s) {
                int confirmPasswordValidCode = ValidationUtils.isValidConfirmPassword(viewBinding.emailTextInputEditText.getText().toString().trim(), viewBinding.newPasswordInputEditText.getText().toString().trim());
                if (confirmPasswordValidCode > 0) {
                    if (confirmPasswordValidCode == 1) {
                        viewBinding.reEnterNewPasswordTextInputLayout.setError(getString(R.string.password_message_one));
                    }
                    if (confirmPasswordValidCode == 2) {
                        viewBinding.reEnterNewPasswordTextInputLayout.setError(getString(R.string.confirm_password_message_one));
                    }
                    if (confirmPasswordValidCode == 3) {
                        viewBinding.reEnterNewPasswordTextInputLayout.setError(getString(R.string.confirm_password_message_two));
                    }
                    if (confirmPasswordValidCode == 4) {
                        viewBinding.reEnterNewPasswordTextInputLayout.setError(getString(R.string.confirm_password_message_three));
                    }
                }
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
                    showSnackBar(viewBinding.fragmentChangePassword, getString(R.string.something_went_wrong_please_try_again));
                } else {
                    showSnackBar(viewBinding.fragmentChangePassword, error);
                }
            }
        };
        viewModel.userOtpError().observe(this, userOtpError);

        final Observer<User> userOtpSuccessObserver = new Observer<User>() {
            @Override
            public void onChanged(User user) {
                hideProgressDialog();
                viewBinding.userNameTextInputEditText.setText("");
                viewBinding.emailTextInputEditText.setText("");
                viewBinding.newPasswordInputEditText.setText("");

                viewBinding.userNameTextInputLayout.setErrorEnabled(false);
                viewBinding.userNameTextInputLayout.setError("");
                viewBinding.newPasswordTextInputLayout.setErrorEnabled(false);
                viewBinding.newPasswordTextInputLayout.setError("");
                viewBinding.reEnterNewPasswordTextInputLayout.setErrorEnabled(false);
                viewBinding.reEnterNewPasswordTextInputLayout.setError("");
                navController.popBackStack();
                showSnackBar(viewBinding.fragmentChangePassword, "Password Updated Successfully");
            }
        };
        viewModel.userOtpSuccess().observe(this, userOtpSuccessObserver);
    }

    @Override
    protected void setOnClickListener() {
        viewBinding.updateMaterialButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String currentPassword = viewBinding.userNameTextInputEditText.getText().toString();
                String newPassword = viewBinding.emailTextInputEditText.getText().toString();
                String confirmPassword = viewBinding.newPasswordInputEditText.getText().toString();
                if (changePasswordButtonValidation(currentPassword, newPassword, confirmPassword)) {
                    viewModel.changePassword(sharedPreferencesHelper.getUserId(), currentPassword, newPassword);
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

    private boolean changePasswordButtonValidation(String currentPassword, String newPassword, String reEnterNewPassword) {
        int passwordValidCode = ValidationUtils.isValidPassword(newPassword);
        int confirmPasswordValidCode = ValidationUtils.isValidConfirmPassword(newPassword, reEnterNewPassword);

        if (currentPassword.equalsIgnoreCase("")) {
            viewBinding.userNameTextInputLayout.setErrorEnabled(true);
            viewBinding.userNameTextInputLayout.setError("Please Enter Current Password");
        } else {
            viewBinding.userNameTextInputLayout.setErrorEnabled(false);
            viewBinding.userNameTextInputLayout.setError("");
        }
        if (passwordValidCode > 0) {
            if (passwordValidCode == 1) {
                viewBinding.newPasswordTextInputLayout.setError(getString(R.string.password_message_one));
                return false;
            } else if (passwordValidCode == 2) {
                viewBinding.newPasswordTextInputLayout.setError(getString(R.string.password_message_two));
                return false;
            } else if (passwordValidCode == 3) {
                viewBinding.newPasswordTextInputLayout.setError(getString(R.string.password_message_three));
                return false;
            } else if (passwordValidCode == 4) {
                viewBinding.newPasswordTextInputLayout.setError(getString(R.string.password_message_four));
                return false;
            } else if (passwordValidCode == 5) {
                viewBinding.newPasswordTextInputLayout.setError(getString(R.string.password_message_five));
                return false;
            } else if (passwordValidCode == 6) {
                viewBinding.newPasswordTextInputLayout.setError(getString(R.string.password_message_six));
                return false;
            } else if (passwordValidCode == 7) {
                viewBinding.newPasswordTextInputLayout.setError(getString(R.string.password_message_seven));
                return false;
            } else if (passwordValidCode == 8) {
                viewBinding.newPasswordTextInputLayout.setError(getString(R.string.password_message_eight));
                return false;
            }
        } else if (confirmPasswordValidCode > 0) {
            if (confirmPasswordValidCode == 1) {
                viewBinding.reEnterNewPasswordTextInputLayout.setError(getString(R.string.password_message_one));
                return false;
            } else if (confirmPasswordValidCode == 2) {
                viewBinding.reEnterNewPasswordTextInputLayout.setError(getString(R.string.confirm_password_message_one));
                return false;
            } else if (confirmPasswordValidCode == 3) {
                viewBinding.reEnterNewPasswordTextInputLayout.setError(getString(R.string.confirm_password_message_two));
                return false;
            } else if (confirmPasswordValidCode == 4) {
                viewBinding.reEnterNewPasswordTextInputLayout.setError(getString(R.string.confirm_password_message_three));
                return false;
            }
        }
        return true;
    }

    @Override
    public void onResume() {
        super.onResume();
        viewBinding.userNameTextInputLayout.setErrorEnabled(false);
        viewBinding.userNameTextInputLayout.setError("");
        viewBinding.newPasswordTextInputLayout.setErrorEnabled(false);
        viewBinding.newPasswordTextInputLayout.setError("");
        viewBinding.reEnterNewPasswordTextInputLayout.setErrorEnabled(false);
        viewBinding.reEnterNewPasswordTextInputLayout.setError("");
    }
}