package com.rkkalyan.app.ui.home.fragment.notification.adapter;

import android.content.Context;

import androidx.annotation.NonNull;

import com.library.adapter.recyclerview.adapter.BaseSingleItemAdapter;
import com.library.adapter.recyclerview.adapter.BaseViewHolder;
import com.rkkalyan.app.R;
import com.rkkalyan.app.model.NotificationModel;

public class NotificationAdapter extends BaseSingleItemAdapter<NotificationModel, BaseViewHolder> {

    private final Context context;

    public NotificationAdapter(Context context) {
        this.context = context;
    }

    @Override
    protected int getViewHolderLayoutResId() {
        return R.layout.item_notification;
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, NotificationModel item, int position) {
        if (item != null) {
            viewHolder.setText(R.id.tvNotificationTitle, item.getTitle());
            viewHolder.setText(R.id.tvNotificationMessage, item.getMessage());
            viewHolder.setText(R.id.tvNotificationTime, item.getFormattedCreatedAt());
        }
    }
}
