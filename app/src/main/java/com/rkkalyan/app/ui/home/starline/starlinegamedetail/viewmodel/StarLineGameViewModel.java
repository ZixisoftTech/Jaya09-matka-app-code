package com.rkkalyan.app.ui.home.starline.starlinegamedetail.viewmodel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.rkkalyan.app.data.remote.ApiCallback;
import com.rkkalyan.app.data.remote.ApiResponseArray;
import com.rkkalyan.app.data.remote.ApiResponseObject;
import com.rkkalyan.app.data.remote.exception.NetworkException;
import com.rkkalyan.app.data.repository.LocalRepository;
import com.rkkalyan.app.data.repository.RemoteRepository;
import com.rkkalyan.app.model.History;
import com.rkkalyan.app.model.Market;
import com.rkkalyan.app.model.User;

import java.util.ArrayList;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;
import retrofit2.Response;

@HiltViewModel
public class StarLineGameViewModel extends ViewModel {

    private LocalRepository localRepository;
    private RemoteRepository remoteRepository;

    private MutableLiveData<Market> userSuccess = new MutableLiveData<>();
    private MutableLiveData<String> userError = new MutableLiveData<>();
    private MutableLiveData<User> userOtpSuccess = new MutableLiveData<>();
    private MutableLiveData<String> userOtpError = new MutableLiveData<>();

    @Inject
    public StarLineGameViewModel(LocalRepository localRepository, RemoteRepository remoteRepository) {
        this.localRepository = localRepository;
        this.remoteRepository = remoteRepository;
    }

    public MutableLiveData<Market> userSuccess() {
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


    public void gameBid(String user_id,
                        String game_id,
                        String market_type,
                        String single_digit,
                        String single_pana,
                        String double_pana,
                        String triple_pana,
                        String left_digit,
                        String right_digit,
                        String double_digit,
                        String bid_point) {
        remoteRepository.gameBid(user_id, game_id, market_type, single_digit, single_pana, double_pana, triple_pana,left_digit,
                right_digit,double_digit, bid_point).enqueue(new ApiCallback<ApiResponseObject<Market>>() {
            @Override
            public void onSuccess(Response<ApiResponseObject<Market>> response) {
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

    public void gameBidNew(String user_id,
                           String game_id,
                           String market_type,
                           String total_point,
                           String bids) {
        remoteRepository.gameBidNew(user_id, game_id, market_type, total_point, bids)
                .enqueue(new ApiCallback<ApiResponseObject<Market>>() {
                    @Override
                    public void onSuccess(Response<ApiResponseObject<Market>> response) {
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



    private MutableLiveData<ArrayList<History>> bidHistoryUserSuccess = new MutableLiveData<>();
    private MutableLiveData<String> bidHistoryUserError = new MutableLiveData<>();


    public MutableLiveData<ArrayList<History>> bidHistoryUserSuccess() {
        return bidHistoryUserSuccess;
    }

    public MutableLiveData<String> bidHistoryUserError() {
        return bidHistoryUserError;
    }

    public void history2(String user_id,
                         String start_date,
                         String end_date,
                         String type,
                         String table,
                         String game_type,
                         String marketId)
    {
        remoteRepository.history2(user_id, start_date, end_date, type, table, game_type,marketId).enqueue(new ApiCallback<ApiResponseArray<History>>() {
            @Override
            public void onSuccess(Response<ApiResponseArray<History>> response) {
                if (response.body() != null) {
                    if (response.isSuccessful()) {
                        if (response.body().isError()) {
                            bidHistoryUserError.setValue(response.body().getMessage());
                        } else {
                            bidHistoryUserSuccess.setValue(response.body().getData());
                        }
                    } else {
                        bidHistoryUserError.setValue(response.body().getMessage());
                    }
                } else
                    bidHistoryUserError.setValue(null);
            }

            @Override
            public void onFailure(NetworkException networkException) {
                bidHistoryUserError.setValue(networkException.getDisplayMessage());
            }
        });

    }
}
