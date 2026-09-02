package com.rkkalyan.app.ui.home.viewmodel;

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
public class HomeViewModel extends ViewModel {

    private LocalRepository localRepository;
    private RemoteRepository remoteRepository;

    private MutableLiveData<User> userSuccess = new MutableLiveData<>();
    private MutableLiveData<String> userError = new MutableLiveData<>();

    @Inject
    public HomeViewModel(LocalRepository localRepository, RemoteRepository remoteRepository) {
        this.localRepository = localRepository;
        this.remoteRepository = remoteRepository;
    }

    public MutableLiveData<User> userSuccess() {
        return userSuccess;
    }

    public MutableLiveData<String> userError() {
        return userError;
    }

    public void logout(String id) {
        remoteRepository.logout(id).enqueue(new ApiCallback<ApiResponseObject<User>>() {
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

    private MutableLiveData<User> userOtpSuccess = new MutableLiveData<>();
    private MutableLiveData<String> userOtpError = new MutableLiveData<>();
    public MutableLiveData<User> userOtpSuccess() {
        return userOtpSuccess;
    }

    public MutableLiveData<String> userOtpError() {
        return userOtpError;
    }

    public void fetchProfile(String user_id) {
        remoteRepository.fetchProfile(user_id).enqueue(new ApiCallback<ApiResponseObject<User>>() {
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

    private MutableLiveData<ArrayList<Market>> todayMarketSuccess = new MutableLiveData<>();
    private MutableLiveData<String> todayMarketError = new MutableLiveData<>();

    public MutableLiveData<ArrayList<Market>> todayMarketSuccess() {
        return todayMarketSuccess;
    }

    public MutableLiveData<String> todayMarketError() {
        return todayMarketError;
    }

    public void todayMarkets(String user_id) {
        remoteRepository.todayMarkets(user_id).enqueue(new ApiCallback<ApiResponseArray<Market>>() {
            @Override
            public void onSuccess(Response<ApiResponseArray<Market>> response) {
                if (response.body() != null) {
                    if (response.isSuccessful()) {
                        if (response.body().isError()) {
                            todayMarketError.setValue(response.body().getMessage());
                        } else {
                            todayMarketSuccess.setValue(response.body().getData());
                        }
                    } else {
                        todayMarketError.setValue(response.body().getMessage());
                    }
                } else
                    todayMarketError.setValue(null);
            }

            @Override
            public void onFailure(NetworkException networkException) {
                todayMarketError.setValue(networkException.getDisplayMessage());
            }
        });

    }




    private MutableLiveData<Home>   gameSettingSuccess = new MutableLiveData<>();
    private MutableLiveData<String> gameSettingError = new MutableLiveData<>();

    public MutableLiveData<Home> gameSettingSuccess() {
        return gameSettingSuccess;
    }

    public MutableLiveData<String> gameSettingError() {
        return gameSettingError;
    }

    public void getHomePage() {
        remoteRepository.getHomePage().enqueue(new ApiCallback<ApiResponseObject<Home>>() {
            @Override
            public void onSuccess(Response<ApiResponseObject<Home>> response) {
                if (response.body() != null) {
                    if (response.isSuccessful()) {
                        if (response.body().isError()) {
                            gameSettingError.setValue(response.body().getMessage());
                        } else {
                            gameSettingSuccess.setValue(response.body().getData());
                        }
                    } else {
                        gameSettingError.setValue(response.body().getMessage());
                    }
                } else
                    gameSettingError.setValue(null);
            }

            @Override
            public void onFailure(NetworkException networkException) {
                gameSettingError.setValue(networkException.getDisplayMessage());
            }
        });

    }


}
