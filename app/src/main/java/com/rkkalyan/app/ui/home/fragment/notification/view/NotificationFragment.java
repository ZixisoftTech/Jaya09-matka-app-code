package com.rkkalyan.app.ui.home.fragment.notification.view;

import android.view.View;
import android.view.WindowManager;

import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.rkkalyan.app.databinding.FragmentNotificationBinding;
import com.rkkalyan.app.model.NotificationModel;
import com.rkkalyan.app.ui.base.BaseFragment;
import com.rkkalyan.app.ui.home.fragment.notification.adapter.NotificationAdapter;
import com.rkkalyan.app.ui.home.fragment.notification.viewmodel.NotificationViewModel;

import java.util.ArrayList;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class NotificationFragment extends BaseFragment<FragmentNotificationBinding> {

    private NotificationViewModel viewModel;
    private NotificationAdapter notificationAdapter;
    private ArrayList<NotificationModel> notificationList = new ArrayList<>();

    @Override
    protected FragmentNotificationBinding getViewBinding() {
        return FragmentNotificationBinding.inflate(getLayoutInflater());
    }

    @Override
    protected void initializeViewModel() {
        viewModel = createViewModel(NotificationViewModel.class);
    }

    @Override
    protected void initializeToolBar() {

    }

    @Override
    protected void initializeObject() {
        viewBinding.notificationRecyclerView.setHasFixedSize(true);
        viewBinding.notificationRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        notificationAdapter = new NotificationAdapter(getContext());
        notificationAdapter.addArrayList(notificationList);
        viewBinding.notificationRecyclerView.setAdapter(notificationAdapter);

        viewModel.fetchNotifications();
        showProgressDialog();
    }

    @Override
    protected void addTextChangedListener() {

    }

    @Override
    protected void setOnFocusChangeListener() {

    }

    @Override
    protected void observeViewModel() {
        viewModel.getNotificationError().observe(getViewLifecycleOwner(), new Observer<String>() {
            @Override
            public void onChanged(@Nullable String error) {
                hideProgressDialog();
                if (error != null && !error.isEmpty()) {
                    viewBinding.errorTextView.setText(error);
                } else {
                    viewBinding.errorTextView.setText("Notifications not found");
                }
                viewBinding.errorImageView.setVisibility(View.VISIBLE);
                viewBinding.errorTextView.setVisibility(View.VISIBLE);
                viewBinding.notificationRecyclerView.setVisibility(View.GONE);
            }
        });

        viewModel.getNotificationSuccess().observe(getViewLifecycleOwner(), new Observer<ArrayList<NotificationModel>>() {
            @Override
            public void onChanged(ArrayList<NotificationModel> notifications) {
                hideProgressDialog();
                if (notifications != null && !notifications.isEmpty()) {
                    notificationAdapter.clearAllItem();
                    notificationList = notifications;
                    notificationAdapter.addArrayList(notificationList);
                    viewBinding.errorImageView.setVisibility(View.GONE);
                    viewBinding.errorTextView.setVisibility(View.GONE);
                    viewBinding.notificationRecyclerView.setVisibility(View.VISIBLE);
                } else {
                    viewBinding.errorImageView.setVisibility(View.VISIBLE);
                    viewBinding.errorTextView.setVisibility(View.VISIBLE);
                    viewBinding.notificationRecyclerView.setVisibility(View.GONE);
                }
            }
        });
    }

    @Override
    protected void setOnClickListener() {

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
            if (getActivity() != null) {
                getActivity().getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
            }
        }
    }

    @Override
    public void hideProgressDialog() {
        if (viewBinding.progressDialog.pleaseWaitProgressBar.getVisibility() == View.VISIBLE) {
            viewBinding.progressDialog.pleaseWaitProgressBar.setVisibility(View.GONE);
            if (getActivity() != null) {
                getActivity().getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
            }
        }
    }
}
