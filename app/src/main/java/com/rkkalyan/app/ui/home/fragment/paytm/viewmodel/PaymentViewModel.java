package com.rkkalyan.app.ui.home.fragment.paytm.viewmodel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.rkkalyan.app.data.remote.ApiCallback;
import com.rkkalyan.app.data.remote.ApiResponseObject;
import com.rkkalyan.app.data.remote.exception.NetworkException;
import com.rkkalyan.app.data.repository.LocalRepository;
import com.rkkalyan.app.data.repository.RemoteRepository;
import com.rkkalyan.app.model.History;
import com.rkkalyan.app.model.TransactionHistory;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;
import retrofit2.Response;

@HiltViewModel
public class PaymentViewModel extends ViewModel {

    private LocalRepository localRepository;
    private RemoteRepository remoteRepository;

    private MutableLiveData<History> userSuccess = new MutableLiveData<>();
    private MutableLiveData<String> userError = new MutableLiveData<>();
    private MutableLiveData<History> userOtpSuccess = new MutableLiveData<>();
    private MutableLiveData<String> userOtpError = new MutableLiveData<>();
    private MutableLiveData<TransactionHistory> getUpiSuccess = new MutableLiveData<>();
    private MutableLiveData<String> getUpiError = new MutableLiveData<>();

    @Inject
    public PaymentViewModel(LocalRepository localRepository, RemoteRepository remoteRepository) {
        this.localRepository = localRepository;
        this.remoteRepository = remoteRepository;
    }

    public MutableLiveData<History> userSuccess() {
        return userSuccess;
    }

    public MutableLiveData<String> userError() {
        return userError;
    }

    public MutableLiveData<History> userOtpSuccess() {
        return userOtpSuccess;
    }

    public MutableLiveData<String> userOtpError() {
        return userOtpError;
    }


    public void updateUpi(String user_id,
                          String type,
                          String upiId
    ) {
        remoteRepository.updateUpi(user_id, type, upiId).enqueue(new ApiCallback<ApiResponseObject<History>>() {
            @Override
            public void onSuccess(Response<ApiResponseObject<History>> response) {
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

    public void howToPlay() {
        remoteRepository.howToPlay().enqueue(new ApiCallback<ApiResponseObject<History>>() {
            @Override
            public void onSuccess(Response<ApiResponseObject<History>> response) {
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


    public MutableLiveData<TransactionHistory> getUpiSuccess() {
        return getUpiSuccess;
    }

    public MutableLiveData<String> getUpiError() {
        return getUpiError;
    }


    public void getUpi(String userId, String type) {
        remoteRepository.getUpi(userId, type).enqueue(new ApiCallback<ApiResponseObject<TransactionHistory>>() {
            @Override
            public void onSuccess(Response<ApiResponseObject<TransactionHistory>> response) {
                if (response.body() != null) {
                    if (response.isSuccessful()) {
                        if (response.body().isError()) {
                            getUpiError.setValue(response.body().getMessage());
                        } else {
                            getUpiSuccess.setValue(response.body().getData());
                        }
                    } else {
                        getUpiError.setValue(response.body().getMessage());
                    }
                } else
                    getUpiError.setValue(null);
            }

            @Override
            public void onFailure(NetworkException networkException) {
                getUpiError.setValue(networkException.getDisplayMessage());
            }
        });

    }



    private MutableLiveData<History> addBankDetailSuccess = new MutableLiveData<>();
    private MutableLiveData<String> addBankDetailError = new MutableLiveData<>();

    public MutableLiveData<History> addBankDetailSuccess() {
        return addBankDetailSuccess;
    }

    public MutableLiveData<String> addBankDetailError() {
        return addBankDetailError;
    }


    public void addBankDetails(String user_id,
                               String bank_name,
                               String user_name,
                               String bank_account_number,
                               String ifsc_code,
                               String bank_address
    ) {
        remoteRepository.addBankDetails(user_id, bank_name,user_name, bank_account_number, ifsc_code, bank_address)

                .enqueue(new ApiCallback<ApiResponseObject<History>>() {
                    @Override
                    public void onSuccess(Response<ApiResponseObject<History>> response) {
                        if (response.body() != null) {
                            if (response.isSuccessful()) {
                                if (response.body().isError()) {
                                    addBankDetailError.setValue(response.body().getMessage());
                                } else {
                                    addBankDetailSuccess.setValue(response.body().getData());
                                }
                            } else {
                                addBankDetailError.setValue(response.body().getMessage());
                            }
                        } else
                            addBankDetailError.setValue(null);
                    }

                    @Override
                    public void onFailure(NetworkException networkException) {
                        addBankDetailError.setValue(networkException.getDisplayMessage());
                    }
                });

    }



    private MutableLiveData<TransactionHistory> getBankDetailSuccess = new MutableLiveData<>();
    private MutableLiveData<String> getBankDetailError = new MutableLiveData<>();

    public MutableLiveData<TransactionHistory> getBankDetailSuccess() {
        return getBankDetailSuccess;
    }

    public MutableLiveData<String> getBankDetailError() {
        return getBankDetailError;
    }


    public void getBankDetails(String userId) {
        remoteRepository.getBankDetails(userId).enqueue(new ApiCallback<ApiResponseObject<TransactionHistory>>() {
            @Override
            public void onSuccess(Response<ApiResponseObject<TransactionHistory>> response) {
                if (response.body() != null) {
                    if (response.isSuccessful()) {
                        if (response.body().isError()) {
                            getBankDetailError.setValue(response.body().getMessage());
                        } else {
                            getBankDetailSuccess.setValue(response.body().getData());
                        }
                    } else {
                        getBankDetailError.setValue(response.body().getMessage());
                    }
                } else
                    getBankDetailError.setValue(null);
            }

            @Override
            public void onFailure(NetworkException networkException) {
                getBankDetailError.setValue(networkException.getDisplayMessage());
            }
        });

    }


}
