package com.rkkalyan.app.ui.home.fragment.galidisawar.adapter;

import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.library.adapter.recyclerview.adapter.BaseSingleItemAdapter;
import com.library.adapter.recyclerview.adapter.BaseViewHolder;
import com.rkkalyan.app.R;
import com.rkkalyan.app.model.StarLine;

public class GaliDisawarRecyclerViewAdapter extends BaseSingleItemAdapter<StarLine, BaseViewHolder> {

    private Context context;

    public GaliDisawarRecyclerViewAdapter(Context context) {
        addChildClickViewIds(R.id.videoImageView);
        this.context = context;
    }

    @Override
    protected int getViewHolderLayoutResId() {
        return R.layout.item_gali_disawar_game;
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, StarLine home, int position) {
        ImageView imageView = viewHolder.findView(R.id.videoImageView);
        TextView textView = viewHolder.findView(R.id.session);
        TextView marketNames = viewHolder.findView(R.id.marketNames);

        marketNames.setText(home.getMarketName());
        if (home.getNumbers() != null) {
            viewHolder.setText(R.id.textView, home.getNumbers().getNumber1() + " " + home.getNumbers().getNumber2());
        } else {
            viewHolder.setText(R.id.textView, "* *");
        }
        viewHolder.setText(R.id.name, home.getStartTime());
        if (home.getStatus() == 0) {
            imageView.setImageResource(R.drawable.ic_video_grey);
            textView.setText("Closed");
            textView.setTextColor(context.getResources().getColor(R.color.red));
        } else {
            imageView.setImageResource(R.drawable.ic_video_green);
            textView.setText("Play");
            textView.setTextColor(context.getResources().getColor(R.color.green));
        }

    }
}
