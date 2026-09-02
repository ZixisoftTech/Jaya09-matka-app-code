package com.rkkalyan.app.ui.home.fragment.notification.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.rkkalyan.app.data.remote.ApiCallback;
import com.rkkalyan.app.data.remote.ApiResponseArray;
import com.rkkalyan.app.data.remote.exception.NetworkException;
import com.rkkalyan.app.data.repository.RemoteRepository;
import com.rkkalyan.app.model.NotificationModel;

import java.util.ArrayList;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;
import retrofit2.Response;

@HiltViewModel
public class NotificationViewModel extends ViewModel {

    private final RemoteRepository remoteRepository;
    private final MutableLiveData<ArrayList<NotificationModel>> notificationSuccess = new MutableLiveData<>();
    private final MutableLiveData<String> notificationError = new MutableLiveData<>();

    @Inject
    public NotificationViewModel(RemoteRepository remoteRepository) {
        this.remoteRepository = remoteRepository;
    }

    public LiveData<ArrayList<NotificationModel>> getNotificationSuccess() {
        return notificationSuccess;
    }

    public LiveData<String> getNotificationError() {
        return notificationError;
    }

    public void fetchNotifications() {
        remoteRepository.getNotifications().enqueue(new ApiCallback<ApiResponseArray<NotificationModel>>() {
            @Override
            public void onSuccess(Response<ApiResponseArray<NotificationModel>> response) {
                if (response.body() != null) {
                    if (response.isSuccessful()) {
                        if (response.body().isError()) {
                            notificationError.setValue(response.body().getMessage());
                        } else {
                            notificationSuccess.setValue(response.body().getData());
                        }
                    } else {
                        notificationError.setValue(response.body().getMessage());
                    }
                } else {
                    notificationError.setValue(null);
                }
            }

            @Override
            public void onFailure(NetworkException networkException) {
                if (networkException != null) {
                    notificationError.setValue(networkException.getDisplayMessage());
                } else {
                    notificationError.setValue(null);
                }
            }
        });
    }
}
