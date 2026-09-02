package com.rkkalyan.app.ui.home.fragment.marketrates.adapter;

import android.content.Context;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.library.adapter.recyclerview.adapter.BaseSingleItemAdapter;
import com.library.adapter.recyclerview.adapter.BaseViewHolder;
import com.rkkalyan.app.R;
import com.rkkalyan.app.model.Home;

public class MarketRatesAdapter extends BaseSingleItemAdapter<Home, BaseViewHolder> {

    private Context context;

    public MarketRatesAdapter(Context context) {
        // addChildClickViewIds(R.id.categoryRowItem);
        this.context = context;
    }

    @Override
    protected int getViewHolderLayoutResId() {
        return R.layout.item_main_rates_fragment;
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, Home home, int position) {
        home.setMarketRatesStart("10");
        TextView textView = viewHolder.findView(R.id.firstAttachmentTextView);
        if (home.getMarketName().equalsIgnoreCase("single_digit")) {
            textView.setText("Single Digit");
        } else if (home.getMarketName().equalsIgnoreCase("jodi_digit")) {
            textView.setText("Double Digit");
        } else if (home.getMarketName().equalsIgnoreCase("single_pana")) {
            textView.setText("Single Pana");
        } else if (home.getMarketName().equalsIgnoreCase("double_pana")) {
            textView.setText("Double Pana");
        } else if (home.getMarketName().equalsIgnoreCase("triple_pana")) {
            textView.setText("Triple Pana");
        } else if (home.getMarketName().equalsIgnoreCase("half_sangam")) {
            textView.setText("Half SanGam");
        } else if (home.getMarketName().equalsIgnoreCase("full_sangam")) {
            textView.setText("Full SanGam");
        }
        //viewHolder.setText(R.id.firstAttachmentTextView, home.getMarketName());
        viewHolder.setText(R.id.startTextView, home.getMarketRatesStart() + " - " + home.getMarketRatesEnd());
    }
}
