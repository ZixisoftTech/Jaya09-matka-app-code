package com.rkkalyan.app.ui.home.fragment.transactionhistory.adapter;

import android.content.Context;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.library.adapter.recyclerview.adapter.BaseSingleItemAdapter;
import com.library.adapter.recyclerview.adapter.BaseViewHolder;
import com.rkkalyan.app.R;
import com.rkkalyan.app.model.TransactionHistory;

public class TransactionHistoryAdapter extends BaseSingleItemAdapter<TransactionHistory, BaseViewHolder> {

    private Context context;

    public TransactionHistoryAdapter(Context context) {
        //addChildClickViewIds(R.id.videoImageView);
        this.context = context;
    }

    @Override
    protected int getViewHolderLayoutResId() {
        return R.layout.item_transaction_history_list;
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, TransactionHistory home, int position) {

        TextView textView = viewHolder.findView(R.id.phoneNumberDefineTextView);
        viewHolder.setText(R.id.dateTextView, home.getCreatedAt());
        viewHolder.setText(R.id.customerNameDefineTextView, home.getAmountType());
        if (home.getAmountType().equalsIgnoreCase("debit")) {
            textView.setTextColor(context.getResources().getColor(R.color.red));
        } else {
            textView.setTextColor(context.getResources().getColor(R.color.green));
        }
        textView.setText("₹ "+home.getAmount());
        viewHolder.setText(R.id.emailDefineTextView, "₹ "+home.getBalanceAmount());
        viewHolder.setText(R.id.singleDigitDefineTextView, home.getRemark());

    }
}
