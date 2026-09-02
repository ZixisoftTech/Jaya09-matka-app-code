package com.rkkalyan.app.ui.login.viewmodel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.rkkalyan.app.data.remote.ApiCallback;
import com.rkkalyan.app.data.remote.ApiResponseObject;
import com.rkkalyan.app.data.remote.exception.NetworkException;
import com.rkkalyan.app.data.repository.LocalRepository;
import com.rkkalyan.app.data.repository.RemoteRepository;
import com.rkkalyan.app.model.Home;
import com.rkkalyan.app.model.User;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;
import retrofit2.Response;

@HiltViewModel
public class LoginViewModel extends ViewModel {

    private LocalRepository localRepository;
    private RemoteRepository remoteRepository;

    private MutableLiveData<User> userSuccess = new MutableLiveData<>();
    private MutableLiveData<String> userError = new MutableLiveData<>();
    private MutableLiveData<User> userOtpSuccess = new MutableLiveData<>();
    private MutableLiveData<String> userOtpError = new MutableLiveData<>();

    @Inject
    public LoginViewModel(LocalRepository localRepository, RemoteRepository remoteRepository) {
        this.localRepository = localRepository;
        this.remoteRepository = remoteRepository;
    }

    public MutableLiveData<User> userSuccess() {
        return userSuccess;
    }

    public MutableLiveData<String> userError() {
        return userError;
    }

    public MutableLiveData<User> userOtpSuccess() {
        return userOtpSuccess;
    }

    public MutableLiveData<String> userOtpError() {
        return userOtpError;
    }


    public void login(String mobileNumber, String password, String fcm_token) {
        remoteRepository.login(mobileNumber, password,fcm_token).enqueue(new ApiCallback<ApiResponseObject<User>>() {
            @Override
            public void onSuccess(Response<ApiResponseObject<User>> response) {
                if (response.body() != null) {
                    if (response.isSuccessful()) {
                        if (response.body().isError()) {
                            userError.setValue(response.body().getMessage());
                        } else {
                            userSuccess.setValue(response.body().getData());
                        }
                    } else {
                        userError.setValue(response.body().getMessage());
                    }
                } else
                    userError.setValue(null);
            }

            @Override
            public void onFailure(NetworkException networkException) {
                userError.setValue(networkException.getDisplayMessage());
            }
        });

    }

    public void otpVerify( String mobileNumber, String otp) {
        remoteRepository.otpVerify(mobileNumber, otp).enqueue(new ApiCallback<ApiResponseObject<User>>() {
            @Override
            public void onSuccess(Response<ApiResponseObject<User>> response) {
                if (response.body() != null) {
                    if (response.isSuccessful()) {
                        if (response.body().isError()) {
                            userOtpError.setValue(response.body().getMessage());
                        } else {
                            userOtpSuccess.setValue(response.body().getData());
                        }
                    } else {
                        userOtpError.setValue(response.body().getMessage());
                    }
                } else
                    userOtpError.setValue(null);
            }

            @Override
            public void onFailure(NetworkException networkException) {
                userOtpError.setValue(networkException.getDisplayMessage());
            }
        });

    }

    private MutableLiveData<User> userResendOtpSuccess = new MutableLiveData<>();
    private MutableLiveData<String> userResendOtpError = new MutableLiveData<>();

    public MutableLiveData<User> userResendOtpSuccess() {
        return userResendOtpSuccess;
    }

    public MutableLiveData<String> userResendOtpError() {
        return userResendOtpError;
    }

    public void resendOtp(String mobileNumber) {
        remoteRepository.resendOtp(mobileNumber).enqueue(new ApiCallback<ApiResponseObject<User>>() {
            @Override
            public void onSuccess(Response<ApiResponseObject<User>> response) {
                if (response.body() != null) {
                    if (response.isSuccessful()) {
                        if (response.body().isError()) {
                            userResendOtpError.setValue(response.body().getMessage());
                        } else {
                            userResendOtpSuccess.setValue(response.body().getData());
                        }
                    } else {
                        userResendOtpError.setValue(response.body().getMessage());
                    }
                } else
                    userResendOtpError.setValue(null);
            }

            @Override
            public void onFailure(NetworkException networkException) {
                userResendOtpError.setValue(networkException.getDisplayMessage());
            }
        });

    }

    private MutableLiveData<User>   forgetPasswordSuccess = new MutableLiveData<>();
    private MutableLiveData<String> forgetPasswordError = new MutableLiveData<>();

    public MutableLiveData<User> forgetPasswordSuccess() {
        return forgetPasswordSuccess;
    }

    public MutableLiveData<String> forgetPasswordError() {
        return forgetPasswordError;
    }

    public void forgotPassword(String mobileNumber) {
        remoteRepository.forgotPassword(mobileNumber).enqueue(new ApiCallback<ApiResponseObject<User>>() {
            @Override
            public void onSuccess(Response<ApiResponseObject<User>> response) {
                if (response.body() != null) {
                    if (response.isSuccessful()) {
                        if (response.body().isError()) {
                            forgetPasswordError.setValue(response.body().getMessage());
                        } else {
                            forgetPasswordSuccess.setValue(response.body().getData());
                        }
                    } else {
                        forgetPasswordError.setValue(response.body().getMessage());
                    }
                } else
                    forgetPasswordError.setValue(null);
            }

            @Override
            public void onFailure(NetworkException networkException) {
                forgetPasswordError.setValue(networkException.getDisplayMessage());
            }
        });

    }


    private MutableLiveData<User>   getOtpUserSuccess = new MutableLiveData<>();
    private MutableLiveData<String> getOtpUserError = new MutableLiveData<>();

    public MutableLiveData<User> getOtpUserSuccess() {
        return getOtpUserSuccess;
    }

    public MutableLiveData<String> getOtpUserError() {
        return getOtpUserError;
    }

    public void sentOtp(String mobile) {
        remoteRepository.sentOtp(mobile).enqueue(new ApiCallback<ApiResponseObject<User>>() {
            @Override
            public void onSuccess(Response<ApiResponseObject<User>> response) {
                if (response.body() != null) {
                    if (response.isSuccessful()) {
                        if (response.body().isError()) {
                            getOtpUserError.setValue(response.body().getMessage());
                        } else {
                            getOtpUserSuccess.setValue(response.body().getData());
                        }
                    } else {
                        getOtpUserError.setValue(response.body().getMessage());
                    }
                } else
                    getOtpUserError.setValue(null);
            }

            @Override
            public void onFailure(NetworkException networkException) {
                getOtpUserError.setValue(networkException.getDisplayMessage());
            }
        });

    }

    private MutableLiveData<User> changePasswordSuccess = new MutableLiveData<>();
    private MutableLiveData<String> changePasswordError = new MutableLiveData<>();

    public MutableLiveData<User> changePasswordSuccess() {
        return changePasswordSuccess;
    }

    public MutableLiveData<String> changePasswordError() {
        return changePasswordError;
    }

    public void resetPassword(String mobile, String current_password, String new_password) {
        remoteRepository.resetPassword(mobile, current_password, new_password).enqueue(new ApiCallback<ApiResponseObject<User>>() {
            @Override
            public void onSuccess(Response<ApiResponseObject<User>> response) {
                if (response.body() != null) {
                    if (response.isSuccessful()) {
                        if (response.body().isError()) {
                            changePasswordError.setValue(response.body().getMessage());
                        } else {
                            changePasswordSuccess.setValue(response.body().getData());
                        }
                    } else {
                        changePasswordError.setValue(response.body().getMessage());
                    }
                } else
                    changePasswordError.setValue(null);
            }

            @Override
            public void onFailure(NetworkException networkException) {
                changePasswordError.setValue(networkException.getDisplayMessage());
            }
        });

    }



    private MutableLiveData<Home>   getSettingSuccess = new MutableLiveData<>();
    private MutableLiveData<String> getSettingError = new MutableLiveData<>();

    public MutableLiveData<Home> getSettingSuccess() {
        return getSettingSuccess;
    }

    public MutableLiveData<String> getSettingError() {
        return getSettingError;
    }



    public void getHomePage() {
        remoteRepository.getHomePage().enqueue(new ApiCallback<ApiResponseObject<Home>>() {
            @Override
            public void onSuccess(Response<ApiResponseObject<Home>> response) {
                if (response.body() != null) {
                    if (response.isSuccessful()) {
                        if (response.body().isError()) {
                            getSettingError.setValue(response.body().getMessage());
                        } else {
                            getSettingSuccess.setValue(response.body().getData());
                        }
                    } else {
                        getSettingError.setValue(response.body().getMessage());
                    }
                } else
                    getSettingError.setValue(null);
            }

            @Override
            public void onFailure(NetworkException networkException) {
                getSettingError.setValue(networkException.getDisplayMessage());
            }
        });

    }


}
