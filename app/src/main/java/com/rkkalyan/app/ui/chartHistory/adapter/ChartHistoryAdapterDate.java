package com.rkkalyan.app.ui.chartHistory.adapter;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.library.adapter.recyclerview.adapter.BaseSingleItemAdapter;
import com.library.adapter.recyclerview.adapter.BaseViewHolder;
import com.rkkalyan.app.model.Market;
import com.rkkalyan.app.R;

import java.util.ArrayList;

public class ChartHistoryAdapterDate extends BaseSingleItemAdapter<Market, BaseViewHolder> {

    private Context context;
    ChartHistoryAdapter chartHistoryAdapter;

    private ArrayList<Market> homeArrayList = new ArrayList<>();

    public ChartHistoryAdapterDate(Context context) {
        this.context = context;
    }

    @Override
    protected int getViewHolderLayoutResId() {
        return R.layout.item_chart_history_date;
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, Market home, int position) {
        viewHolder.setText(R.id.date, home.getStartDate());
        viewHolder.setText(R.id.endDate, home.getEndDate());

        RecyclerView recyclerView = viewHolder.findView(R.id.recyclerView);

        chartHistoryAdapter = new ChartHistoryAdapter(context);
        recyclerView.setLayoutManager(new GridLayoutManager(context, 7));
        recyclerView.setHasFixedSize(true);
        chartHistoryAdapter.clearAllItem();
        chartHistoryAdapter.addArrayList(home.getResults());
        recyclerView.setAdapter(chartHistoryAdapter);

    }


}
