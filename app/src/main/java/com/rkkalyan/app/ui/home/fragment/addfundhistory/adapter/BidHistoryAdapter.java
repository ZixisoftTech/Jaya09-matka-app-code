package com.rkkalyan.app.ui.home.fragment.addfundhistory.adapter;

import android.content.Context;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.library.adapter.recyclerview.adapter.BaseSingleItemAdapter;
import com.library.adapter.recyclerview.adapter.BaseViewHolder;
import com.rkkalyan.app.R;
import com.rkkalyan.app.model.History;

public class BidHistoryAdapter extends BaseSingleItemAdapter<History, BaseViewHolder> {

    private Context context;

    public BidHistoryAdapter(Context context) {
        addChildClickViewIds(R.id.videoImageView);
        this.context = context;
    }

    @Override
    protected int getViewHolderLayoutResId() {
        return R.layout.item_bid_history_list;
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, History home, int position) {
        viewHolder.setText(R.id.dateTextView, home.getCreatedAt());
        viewHolder.setText(R.id.orderModeDescriptionTextView, home.getMarketName());
        viewHolder.setText(R.id.customerNameDefineTextView, home.getType());
        viewHolder.setText(R.id.phoneNumberDefineTextView, home.getSession());
        viewHolder.setText(R.id.emailDefineTextView, home.getBidPoint());

        TextView singleDigitDefineTextView = viewHolder.findView(R.id.singleDigitDefineTextView);
        TextView doubleDigitDefineTextView = viewHolder.findView(R.id.doubleDigitDefineTextView);
        TextView bidPointDefineTextView = viewHolder.findView(R.id.bidPointDefineTextView);
        TextView doublePanaDefineTextView = viewHolder.findView(R.id.doublePanaDefineTextView);
        TextView triplePanaDefineTextView = viewHolder.findView(R.id.triplePanaDefineTextView);
        TextView openPanaDefineTextView = viewHolder.findView(R.id.openPanaDefineTextView);
        TextView closeDigitDefineTextView = viewHolder.findView(R.id.closeDigitDefineTextView);
        TextView closePanaDefineTextView = viewHolder.findView(R.id.closePanaDefineTextView);
        TextView openDigitDefineTextView = viewHolder.findView(R.id.openDigitDefineTextView);
        TextView phoneNumberDefineTextView = viewHolder.findView(R.id.phoneNumberDefineTextView);
        TextView emailDefineTextView = viewHolder.findView(R.id.emailDefineTextView);

        TextView singleDigitTextView = viewHolder.findView(R.id.singleDigitTextView);
        TextView doubleDigitTextView = viewHolder.findView(R.id.doubleDigitTextView);
        TextView bidPointTextView = viewHolder.findView(R.id.bidPointTextView);
        TextView doublePanaTextView = viewHolder.findView(R.id.doublePanaTextView);
        TextView triplePanaTextView = viewHolder.findView(R.id.triplePanaTextView);
        TextView openPanaTextView = viewHolder.findView(R.id.openPanaTextView);
        TextView closeDigitTextView = viewHolder.findView(R.id.closeDigitTextView);
        TextView closePanaTextView = viewHolder.findView(R.id.closePanaTextView);
        TextView openDigitTextView = viewHolder.findView(R.id.openDigitTextView);
        TextView phoneNumberTextView = viewHolder.findView(R.id.phoneNumberTextView);
        TextView emailTextView = viewHolder.findView(R.id.emailTextView);

        if (isEmpty(home.getSingleDigit())) {
            singleDigitDefineTextView.setVisibility(View.GONE);
            singleDigitTextView.setVisibility(View.GONE);
        } else {
            singleDigitDefineTextView.setVisibility(View.VISIBLE);
            singleDigitTextView.setVisibility(View.VISIBLE);
        }
        if (isEmpty(home.getDoubleDigit())) {
            doubleDigitDefineTextView.setVisibility(View.GONE);
            doubleDigitTextView.setVisibility(View.GONE);
        } else {
            doubleDigitDefineTextView.setVisibility(View.VISIBLE);
            doubleDigitTextView.setVisibility(View.VISIBLE);
        }
        if (isEmpty(home.getSinglePana())) {
            bidPointDefineTextView.setVisibility(View.GONE);
            bidPointTextView.setVisibility(View.GONE);
        } else {
            bidPointDefineTextView.setVisibility(View.VISIBLE);
            bidPointTextView.setVisibility(View.VISIBLE);
        }
        if (isEmpty(home.getDoublePana())) {
            doublePanaDefineTextView.setVisibility(View.GONE);
            doublePanaTextView.setVisibility(View.GONE);
        } else {
            doublePanaDefineTextView.setVisibility(View.VISIBLE);
            doublePanaTextView.setVisibility(View.VISIBLE);
        }
        if (isEmpty(home.getTriplePana())) {
            triplePanaDefineTextView.setVisibility(View.GONE);
            triplePanaTextView.setVisibility(View.GONE);
        } else {
            triplePanaDefineTextView.setVisibility(View.VISIBLE);
            triplePanaTextView.setVisibility(View.VISIBLE);
        }
        if (isEmpty(home.getOpenPana())) {
            openPanaDefineTextView.setVisibility(View.GONE);
            openPanaTextView.setVisibility(View.GONE);
        } else {
            openPanaDefineTextView.setVisibility(View.VISIBLE);
            openPanaTextView.setVisibility(View.VISIBLE);
        }
        if (isEmpty(home.getCloseDigit())) {
            closeDigitDefineTextView.setVisibility(View.GONE);
            closeDigitTextView.setVisibility(View.GONE);
        } else {
            closeDigitDefineTextView.setVisibility(View.VISIBLE);
            closeDigitTextView.setVisibility(View.VISIBLE);
        }
        if (isEmpty(home.getClosePana())) {
            closePanaDefineTextView.setVisibility(View.GONE);
            closePanaTextView.setVisibility(View.GONE);
        } else {
            closePanaDefineTextView.setVisibility(View.VISIBLE);
            closePanaTextView.setVisibility(View.VISIBLE);
        }
        if (isEmpty(home.getOpenDigit())) {
            openDigitDefineTextView.setVisibility(View.GONE);
            openDigitTextView.setVisibility(View.GONE);
        } else {
            openDigitDefineTextView.setVisibility(View.VISIBLE);
            openDigitTextView.setVisibility(View.VISIBLE);
        }
        if (isEmpty(home.getSession())) {
            phoneNumberDefineTextView.setVisibility(View.GONE);
            phoneNumberTextView.setVisibility(View.GONE);
        } else {
            phoneNumberDefineTextView.setVisibility(View.VISIBLE);
            phoneNumberTextView.setVisibility(View.VISIBLE);
        }

        singleDigitDefineTextView.setText(home.getSingleDigit() != null ? home.getSingleDigit() : "");
        doubleDigitDefineTextView.setText(home.getDoubleDigit() != null ? home.getDoubleDigit() : "");
        bidPointDefineTextView.setText(home.getSinglePana() != null ? home.getSinglePana() : "");
        doublePanaDefineTextView.setText(home.getDoublePana() != null ? home.getDoublePana() : "");
        triplePanaDefineTextView.setText(home.getTriplePana() != null ? home.getTriplePana() : "");
        openPanaDefineTextView.setText(home.getOpenPana() != null ? home.getOpenPana() : "");
        closeDigitDefineTextView.setText(home.getCloseDigit() != null ? home.getCloseDigit() : "");
        closePanaDefineTextView.setText(home.getClosePana() != null ? home.getClosePana() : "");
        openDigitDefineTextView.setText(home.getOpenDigit() != null ? home.getOpenDigit() : "");

        if (home.getColor() != null && home.getColor().equalsIgnoreCase("green")) {
            emailTextView.setTextColor(context.getResources().getColor(R.color.green));
            emailDefineTextView.setTextColor(context.getResources().getColor(R.color.green));
        } else {
            emailTextView.setTextColor(context.getResources().getColor(R.color.black));
            emailDefineTextView.setTextColor(context.getResources().getColor(R.color.black));
        }
    }

    private boolean isEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }
}
