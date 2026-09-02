package com.rkkalyan.app.ui.home.fragment.addfundhistory.viewmodel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.rkkalyan.app.data.remote.ApiCallback;
import com.rkkalyan.app.data.remote.ApiResponseArray;
import com.rkkalyan.app.data.remote.ApiResponseObject;
import com.rkkalyan.app.data.remote.exception.NetworkException;
import com.rkkalyan.app.data.repository.LocalRepository;
import com.rkkalyan.app.data.repository.RemoteRepository;
import com.rkkalyan.app.model.History;
import com.rkkalyan.app.model.TransactionHistory;
import com.rkkalyan.app.model.User;

import java.util.ArrayList;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;
import retrofit2.Response;

@HiltViewModel
public class HistoryViewModel extends ViewModel {

    private LocalRepository localRepository;
    private RemoteRepository remoteRepository;

    private MutableLiveData<ArrayList<History>> userSuccess = new MutableLiveData<>();
    private MutableLiveData<String> userError = new MutableLiveData<>();

    private MutableLiveData<User> userOtpSuccess = new MutableLiveData<>();
    private MutableLiveData<String> userOtpError = new MutableLiveData<>();

    private MutableLiveData<ArrayList<TransactionHistory>> transactionSuccess = new MutableLiveData<>();
    private MutableLiveData<String> transactionError = new MutableLiveData<>();

    @Inject
    public HistoryViewModel(LocalRepository localRepository, RemoteRepository remoteRepository) {
        this.localRepository = localRepository;
        this.remoteRepository = remoteRepository;
    }

    public MutableLiveData<ArrayList<History>> userSuccess() {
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

    public MutableLiveData<ArrayList<TransactionHistory>> transactionSuccess() {
        return transactionSuccess;
    }

    public MutableLiveData<String> transactionError() {
        return transactionError;
    }


    public void history(String user_id,
                        String start_date,
                        String end_date,
                        String type,
                        String table,
                        String game_type) {
        remoteRepository.history(user_id, start_date, end_date, type,table,game_type).enqueue(new ApiCallback<ApiResponseArray<History>>() {
            @Override
            public void onSuccess(Response<ApiResponseArray<History>> response) {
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



    public void transactionHistory(String user_id,String start_date,String end_date) {
        remoteRepository.transactionHistory(user_id, start_date, end_date).enqueue(new ApiCallback<ApiResponseArray<TransactionHistory>>() {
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
