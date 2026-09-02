package com.rkkalyan.app.ui.home.fragment.addfunds.viewmodel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.rkkalyan.app.data.remote.ApiCallback;
import com.rkkalyan.app.data.remote.ApiResponseArray;
import com.rkkalyan.app.data.remote.ApiResponseObject;
import com.rkkalyan.app.data.remote.exception.NetworkException;
import com.rkkalyan.app.data.repository.LocalRepository;
import com.rkkalyan.app.data.repository.RemoteRepository;
import com.rkkalyan.app.model.Home;
import com.rkkalyan.app.model.TransactionHistory;
import com.rkkalyan.app.model.User;

import java.util.ArrayList;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;
import retrofit2.Response;

@HiltViewModel
public class AddFundsViewModel extends ViewModel {

    private LocalRepository localRepository;
    private RemoteRepository remoteRepository;

    private MutableLiveData<User> userSuccess = new MutableLiveData<>();
    private MutableLiveData<String> userError = new MutableLiveData<>();
    private MutableLiveData<User> userOtpSuccess = new MutableLiveData<>();
    private MutableLiveData<String> userOtpError = new MutableLiveData<>();

    @Inject
    public AddFundsViewModel(LocalRepository localRepository, RemoteRepository remoteRepository) {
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


    public void addBalance(String amount, String userId, String merchant_id) {
        remoteRepository.addBalance(amount, userId, merchant_id).enqueue(new ApiCallback<ApiResponseObject<User>>() {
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

    public void otpVerify(String mobileNumber, String otp) {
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

    private MutableLiveData<User> userWalletSuccess = new MutableLiveData<>();
    private MutableLiveData<String> userWalletError = new MutableLiveData<>();

    public MutableLiveData<User> userWalletSuccess() {
        return userWalletSuccess;
    }

    public MutableLiveData<String> userWalletError() {
        return userWalletError;
    }

    public void amount(String user_id) {
        remoteRepository.amount(user_id).enqueue(new ApiCallback<ApiResponseObject<User>>() {
            @Override
            public void onSuccess(Response<ApiResponseObject<User>> response) {
                if (response.body() != null) {
                    if (response.isSuccessful()) {
                        if (response.body().isError()) {
                            userWalletError.setValue(response.body().getMessage());
                        } else {
                            userWalletSuccess.setValue(response.body().getData());
                        }
                    } else {
                        userWalletError.setValue(response.body().getMessage());
                    }
                } else
                    userWalletError.setValue(null);
            }

            @Override
            public void onFailure(NetworkException networkException) {
                userWalletError.setValue(networkException.getDisplayMessage());
            }
        });

    }


    private MutableLiveData<Home> upiDataSuccess = new MutableLiveData<>();
    private MutableLiveData<String> upiDataError = new MutableLiveData<>();

    public MutableLiveData<Home> upiDataSuccess() {
        return upiDataSuccess;
    }

    public MutableLiveData<String> upiDataError() {
        return upiDataError;
    }

    public void upiSetting() {
        remoteRepository.upiSetting().enqueue(new ApiCallback<ApiResponseObject<Home>>() {
            @Override
            public void onSuccess(Response<ApiResponseObject<Home>> response) {
                if (response.body() != null) {
                    if (response.isSuccessful()) {
                        if (response.body().isError()) {
                            upiDataError.setValue(response.body().getMessage());
                        } else {
                            upiDataSuccess.setValue(response.body().getData());
                        }
                    } else {
                        upiDataError.setValue(response.body().getMessage());
                    }
                } else
                    upiDataError.setValue(null);
            }

            @Override
            public void onFailure(NetworkException networkException) {
                upiDataError.setValue(networkException.getDisplayMessage());
            }
        });

    }

    private MutableLiveData<Home> walletDataSuccess = new MutableLiveData<>();
    private MutableLiveData<String> walletDataError = new MutableLiveData<>();

    public MutableLiveData<Home> walletDataSuccess() {
        return walletDataSuccess;
    }

    public MutableLiveData<String> walletDataError() {
        return walletDataError;
    }

    public void walletSetting() {
        remoteRepository.walletSetting().enqueue(new ApiCallback<ApiResponseObject<Home>>() {
            @Override
            public void onSuccess(Response<ApiResponseObject<Home>> response) {
                if (response.body() != null) {
                    if (response.isSuccessful()) {
                        if (response.body().isError()) {
                            walletDataError.setValue(response.body().getMessage());
                        } else {
                            walletDataSuccess.setValue(response.body().getData());
                        }
                    } else {
                        walletDataError.setValue(response.body().getMessage());
                    }
                } else
                    walletDataError.setValue(null);
            }

            @Override
            public void onFailure(NetworkException networkException) {
                walletDataError.setValue(networkException.getDisplayMessage());
            }
        });

    }


    private MutableLiveData<ArrayList<TransactionHistory>> transactionSuccess = new MutableLiveData<>();
    private MutableLiveData<String> transactionError = new MutableLiveData<>();

    public MutableLiveData<ArrayList<TransactionHistory>> transactionSuccess() {
        return transactionSuccess;
    }

    public MutableLiveData<String> transactionError() {
        return transactionError;
    }

    public void fundHistory(String user_id, String start_date, String end_date, String typ) {
        remoteRepository.fundHistory(user_id, start_date, end_date, typ).enqueue(new ApiCallback<ApiResponseArray<TransactionHistory>>() {
            @Override
            public void onSuccess(Response<ApiResponseArray<TransactionHistory>> response) {
                if (response.body() != null) {
                    if (response.isSuccessful()) {
                        if (response.body().isError()) {
                            transactionError.setValue(response.body().getMessage());
                        } else {
                            transactionSuccess.setValue(response.body().getData());
                        }
                    } else {
                        transactionError.setValue(response.body().getMessage());
                    }
                } else
                    transactionError.setValue(null);
            }

            @Override
            public void onFailure(NetworkException networkException) {
                transactionError.setValue(networkException.getDisplayMessage());
            }
        });

    }
}
