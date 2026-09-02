package com.rkkalyan.app.ui.home.fragment.home.viewmodel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.rkkalyan.app.data.remote.ApiCallback;
import com.rkkalyan.app.data.remote.ApiResponseArray;
import com.rkkalyan.app.data.remote.ApiResponseObject;
import com.rkkalyan.app.data.remote.exception.NetworkException;
import com.rkkalyan.app.data.repository.LocalRepository;
import com.rkkalyan.app.data.repository.RemoteRepository;
import com.rkkalyan.app.model.Home;
import com.rkkalyan.app.model.Market;
import com.rkkalyan.app.model.User;

import java.util.ArrayList;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;
import retrofit2.Response;

@HiltViewModel
public class HomeFragmentViewModel extends ViewModel {

    private LocalRepository localRepository;
    private RemoteRepository remoteRepository;

    private MutableLiveData<Home> userSuccess = new MutableLiveData<>();
    private MutableLiveData<String> userError = new MutableLiveData<>();

    private MutableLiveData<Market> getMarketUserSuccess = new MutableLiveData<>();
    private MutableLiveData<String> getMarketUserError = new MutableLiveData<>();

    private MutableLiveData<ArrayList<Market>> userOtpSuccess = new MutableLiveData<>();
    private MutableLiveData<String> userOtpError = new MutableLiveData<>();

    @Inject
    public HomeFragmentViewModel(LocalRepository localRepository, RemoteRepository remoteRepository) {
        this.localRepository = localRepository;
        this.remoteRepository = remoteRepository;
    }

    public MutableLiveData<Home> userSuccess() {
        return userSuccess;
    }

    public MutableLiveData<String> userError() {
        return userError;
    }

    public MutableLiveData<Market> getMarketUserSuccess() {
        return getMarketUserSuccess;
    }

    public MutableLiveData<String> getMarketUserError() {
        return getMarketUserError;
    }

    public MutableLiveData<ArrayList<Market>> userOtpSuccess() {
        return userOtpSuccess;
    }

    public MutableLiveData<String> userOtpError() {
        return userOtpError;
    }


    public void getHomePage() {
        remoteRepository.getHomePage().enqueue(new ApiCallback<ApiResponseObject<Home>>() {
            @Override
            public void onSuccess(Response<ApiResponseObject<Home>> response) {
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

    public void todayMarkets(String user_id) {
        remoteRepository.todayMarkets(user_id).enqueue(new ApiCallback<ApiResponseArray<Market>>() {
            @Override
            public void onSuccess(Response<ApiResponseArray<Market>> response) {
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

    public void marketStatus(String marketId) {
        remoteRepository.marketStatus(marketId).enqueue(new ApiCallback<ApiResponseObject<Market>>() {
            @Override
            public void onSuccess(Response<ApiResponseObject<Market>> response) {
                if (response.body() != null) {
                    if (response.isSuccessful()) {
                        if (response.body().isError()) {
                            getMarketUserError.setValue(response.body().getMessage());
                        } else {
                            getMarketUserSuccess.setValue(response.body().getData());
                        }
                    } else {
                        getMarketUserError.setValue(response.body().getMessage());
                    }
                } else
                    getMarketUserError.setValue(null);
            }

            @Override
            public void onFailure(NetworkException networkException) {
                getMarketUserError.setValue(networkException.getDisplayMessage());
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
}
