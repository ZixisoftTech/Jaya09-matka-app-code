package com.rkkalyan.app.ui.home.fragment.home.adapter;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;

import com.library.adapter.recyclerview.adapter.BaseSingleItemAdapter;
import com.library.adapter.recyclerview.adapter.BaseViewHolder;
import com.rkkalyan.app.R;
import com.rkkalyan.app.model.Market;

public class CategoryRecyclerViewAdapter extends BaseSingleItemAdapter<Market, BaseViewHolder> {

    private Context context;

    public CategoryRecyclerViewAdapter(Context context) {
        addChildClickViewIds(R.id.marketImage);
        addChildClickViewIds(R.id.playImageView);
        addChildClickViewIds(R.id.linearLayoutFirst);
        this.context = context;
    }

    @Override
    protected int getViewHolderLayoutResId() {
        return R.layout.item_home_fragment;
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, Market home, int position) {
        String button = "";
        viewHolder.setText(R.id.name, home.getMarketName());
        viewHolder.setText(R.id.textView, home.getNumber());
        viewHolder.setText(R.id.openingTime, "Open : " + home.getOpenTime());
        viewHolder.setText(R.id.closeTime, "Close : " + home.getCloseTime());
        ImageView playMaterialCardView = viewHolder.findView(R.id.playImageView);
        ImageView materialCardViewNumbers = viewHolder.findView(R.id.marketImage);

        if (!home.getOpen()) {
            playMaterialCardView.setImageResource(R.drawable.ic_video_grey);
            button = "Closed";
        } else {
            playMaterialCardView.setImageResource(R.drawable.ic_video_green);
             button = "Play";
        }
        //viewHolder.setText(R.id.openingTime2, home.getTime_left_open_time());
        //viewHolder.setText(R.id.closeTime2, home.getTime_left_close_time());

 /*       TextView textView = viewHolder.findView(R.id.firstAttachmentTextView);
        if (!home.getOpen()) {
            button = "Time Over";
            textView.setTextColor(context.getResources().getColor(R.color.red));
        } else {
            textView.setTextColor(context.getResources().getColor(R.color.green));
        }

        if (home.getIs_holiday().equalsIgnoreCase("1")) {
            textView.setTextColor(context.getResources().getColor(R.color.red));
            button = "Today is Holiday";
        }
        textView.setText(button);*/


        LinearLayout timeRelativeLayout = viewHolder.findView(R.id.timeRelativeLayout);

        if (home.getOn_wallet().equalsIgnoreCase("0")) {
            playMaterialCardView.setVisibility(View.GONE);
            materialCardViewNumbers.setVisibility(View.GONE);
            timeRelativeLayout.setVisibility(View.GONE);
        } else {
            playMaterialCardView.setVisibility(View.VISIBLE);
            materialCardViewNumbers.setVisibility(View.VISIBLE);
            timeRelativeLayout.setVisibility(View.VISIBLE);
        }

    }
}
