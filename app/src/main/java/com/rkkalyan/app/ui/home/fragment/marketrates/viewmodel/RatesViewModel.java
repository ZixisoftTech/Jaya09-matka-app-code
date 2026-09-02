package com.rkkalyan.app.ui.home.fragment.marketrates.viewmodel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.rkkalyan.app.data.remote.ApiCallback;
import com.rkkalyan.app.data.remote.ApiResponseArray;
import com.rkkalyan.app.data.remote.ApiResponseObject;
import com.rkkalyan.app.data.remote.exception.NetworkException;
import com.rkkalyan.app.data.repository.LocalRepository;
import com.rkkalyan.app.data.repository.RemoteRepository;
import com.rkkalyan.app.model.History;
import com.rkkalyan.app.model.Home;

import java.util.ArrayList;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;
import retrofit2.Response;

@HiltViewModel
public class RatesViewModel extends ViewModel {

    private LocalRepository localRepository;
    private RemoteRepository remoteRepository;

    private MutableLiveData<ArrayList<Home>> userSuccess = new MutableLiveData<>();
    private MutableLiveData<String> userError = new MutableLiveData<>();
    private MutableLiveData<History> userOtpSuccess = new MutableLiveData<>();
    private MutableLiveData<String> userOtpError = new MutableLiveData<>();

    @Inject
    public RatesViewModel(LocalRepository localRepository, RemoteRepository remoteRepository) {
        this.localRepository = localRepository;
        this.remoteRepository = remoteRepository;
    }

    public MutableLiveData<ArrayList<Home>>  userSuccess() {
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


    public void gameRate(String game_type) {
        remoteRepository.gameRate(game_type).enqueue(new ApiCallback<ApiResponseArray<Home>>() {
            @Override
            public void onSuccess(Response<ApiResponseArray<Home>> response) {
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


}
