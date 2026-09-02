package com.rkkalyan.app.ui.home.starline.history.adapter;

import android.content.Context;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.library.adapter.recyclerview.adapter.BaseSingleItemAdapter;
import com.library.adapter.recyclerview.adapter.BaseViewHolder;
import com.rkkalyan.app.R;
import com.rkkalyan.app.model.History;

public class StarLineHistoryAdapter extends BaseSingleItemAdapter<History, BaseViewHolder> {

    private Context context;
    private String input;

    public StarLineHistoryAdapter(Context context, String input) {
        addChildClickViewIds(R.id.videoImageView);
        this.context = context;
        this.input = input;
    }

    @Override
    protected int getViewHolderLayoutResId() {
        return R.layout.item_starline_history_list;
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, History home, int position) {

        viewHolder.setText(R.id.dateTextView, home.getCreatedAt());
        viewHolder.setText(R.id.customerNameDefineTextView, home.getMarketName());
        viewHolder.setText(R.id.emailDefineTextView, home.getBidPoint());

        TextView singleDigitDefineTextView = viewHolder.findView(R.id.singleDigitDefineTextView);
        TextView bidPointDefineTextView = viewHolder.findView(R.id.bidPointDefineTextView);
        TextView doublePanaDefineTextView = viewHolder.findView(R.id.doublePanaDefineTextView);
        TextView triplePanaDefineTextView = viewHolder.findView(R.id.triplePanaDefineTextView);
        TextView leftDigitDefineTextView = viewHolder.findView(R.id.leftDigitDefineTextView);
        TextView rightDigitDefineTextView = viewHolder.findView(R.id.rightDigitDefineTextView);
        TextView jodiDigitDefineTextView = viewHolder.findView(R.id.jodiDigitDefineTextView);
        TextView emailDefineTextView = viewHolder.findView(R.id.emailDefineTextView);

        TextView singleDigitTextView = viewHolder.findView(R.id.singleDigitTextView);
        TextView bidPointTextView = viewHolder.findView(R.id.bidPointTextView);
        TextView doublePanaTextView = viewHolder.findView(R.id.doublePanaTextView);
        TextView triplePanaTextView = viewHolder.findView(R.id.triplePanaTextView);
        TextView leftDigitTextView = viewHolder.findView(R.id.leftDigitTextView);
        TextView rightDigitTextView = viewHolder.findView(R.id.rightDigitTextView);
        TextView jodiDigitTextView = viewHolder.findView(R.id.jodiDigitTextView);
        TextView emailTextView = viewHolder.findView(R.id.emailTextView);


        if (home.getSingleDigit() == null || home.getSingleDigit().equalsIgnoreCase("")) {
            singleDigitDefineTextView.setVisibility(View.GONE);
            singleDigitTextView.setVisibility(View.GONE);
        } else {
            singleDigitDefineTextView.setVisibility(View.VISIBLE);
            singleDigitTextView.setVisibility(View.VISIBLE);
            singleDigitDefineTextView.setText(home.getSingleDigit());
        }

        if (home.getStarLineSinglePanna() == null || home.getStarLineSinglePanna().equalsIgnoreCase("")) {
            bidPointDefineTextView.setVisibility(View.GONE);
            bidPointTextView.setVisibility(View.GONE);
        } else {
            bidPointDefineTextView.setVisibility(View.VISIBLE);
            bidPointTextView.setVisibility(View.VISIBLE);
            bidPointDefineTextView.setText(home.getStarLineSinglePanna());
        }
        if (home.getStarLineDoublePanna() == null || home.getStarLineDoublePanna().equalsIgnoreCase("")) {
            doublePanaDefineTextView.setVisibility(View.GONE);
            doublePanaTextView.setVisibility(View.GONE);
        } else {
            doublePanaDefineTextView.setVisibility(View.VISIBLE);
            doublePanaTextView.setVisibility(View.VISIBLE);
            doublePanaDefineTextView.setText(home.getStarLineDoublePanna());
        }
        if (home.getStarLineTriplePanna() == null || home.getStarLineTriplePanna().equalsIgnoreCase("")) {
            triplePanaDefineTextView.setVisibility(View.GONE);
            triplePanaTextView.setVisibility(View.GONE);
        } else {
            triplePanaDefineTextView.setVisibility(View.VISIBLE);
            triplePanaTextView.setVisibility(View.VISIBLE);
            triplePanaDefineTextView.setText(home.getStarLineTriplePanna());
        }

        if (home.getLeft_digit() == null || home.getLeft_digit().equalsIgnoreCase("")) {
            leftDigitTextView.setVisibility(View.GONE);
            leftDigitDefineTextView.setVisibility(View.GONE);
        } else {
            leftDigitTextView.setVisibility(View.VISIBLE);
            leftDigitDefineTextView.setVisibility(View.VISIBLE);
            leftDigitDefineTextView.setText(home.getLeft_digit());

        }
        if (home.getRight_digit() == null || home.getRight_digit().equalsIgnoreCase("")) {
            rightDigitTextView.setVisibility(View.GONE);
            rightDigitDefineTextView.setVisibility(View.GONE);
        } else {
            rightDigitTextView.setVisibility(View.VISIBLE);
            rightDigitDefineTextView.setVisibility(View.VISIBLE);
            rightDigitDefineTextView.setText(home.getRight_digit());

        }
        if (home.getDoubleDigit() == null || home.getDoubleDigit().equalsIgnoreCase("")) {
            jodiDigitTextView.setVisibility(View.GONE);
            jodiDigitDefineTextView.setVisibility(View.GONE);
        } else {
            jodiDigitTextView.setVisibility(View.VISIBLE);
            jodiDigitDefineTextView.setVisibility(View.VISIBLE);
            jodiDigitDefineTextView.setText(home.getDoubleDigit());
        }

        if (home.getColor() != null && home.getColor().equalsIgnoreCase("green")) {
            emailTextView.setTextColor(context.getResources().getColor(R.color.green));
            emailDefineTextView.setTextColor(context.getResources().getColor(R.color.green));
        } else {
            emailTextView.setTextColor(context.getResources().getColor(R.color.black));
            emailDefineTextView.setTextColor(context.getResources().getColor(R.color.black));
        }
    }
}
