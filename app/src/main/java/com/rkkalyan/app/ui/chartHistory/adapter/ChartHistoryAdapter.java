package com.rkkalyan.app.ui.chartHistory.adapter;

import android.content.Context;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.library.adapter.recyclerview.adapter.BaseSingleItemAdapter;
import com.library.adapter.recyclerview.adapter.BaseViewHolder;
import com.rkkalyan.app.R;
import com.rkkalyan.app.model.Market;

public class ChartHistoryAdapter extends BaseSingleItemAdapter<Market.Result, BaseViewHolder> {

    private Context context;

    public ChartHistoryAdapter(Context context) {
        this.context = context;
    }

    @Override
    protected int getViewHolderLayoutResId() {
        return R.layout.item_chart_history;
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, Market.Result home, int position) {
        viewHolder.setText(R.id.day, home.getDay());
        char one = home.getOpenPanna().charAt(0);
        char two = home.getOpenPanna().charAt(1);
        char three = home.getOpenPanna().charAt(2);

        char oneLastThree = home.getClosePanna().charAt(0);
        char twoLastThree = home.getClosePanna().charAt(1);
        char threeLastThree = home.getClosePanna().charAt(2);
        TextView firstThree = viewHolder.findView(R.id.firstThree);
        TextView lastThree = viewHolder.findView(R.id.lastThree);


        firstThree.setText(String.valueOf(one) + "\n" +
                String.valueOf(two) + "\n" +
                String.valueOf(three) + "\n"
        );

        TextView middleTwo = viewHolder.findView(R.id.middleTwo);
        middleTwo.setText(home.getJodi());
        if (home.isColor()) {
            middleTwo.setTextColor(context.getResources().getColor(R.color.red));
            firstThree.setTextColor(context.getResources().getColor(R.color.red));
            lastThree.setTextColor(context.getResources().getColor(R.color.red));
        }

        lastThree.setText(String.valueOf(oneLastThree) + "\n" +
                String.valueOf(twoLastThree) + "\n" +
                String.valueOf(threeLastThree) + "\n");

    }
}
