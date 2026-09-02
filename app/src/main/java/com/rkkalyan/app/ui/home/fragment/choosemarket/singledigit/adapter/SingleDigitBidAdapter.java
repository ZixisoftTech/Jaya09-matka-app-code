package com.rkkalyan.app.ui.home.fragment.choosemarket.singledigit.adapter;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.rkkalyan.app.databinding.ItemSingleDigitBidBinding;
import com.rkkalyan.app.ui.home.fragment.choosemarket.singledigit.model.SingleDigitBidItem;

import java.util.List;

public class SingleDigitBidAdapter extends RecyclerView.Adapter<SingleDigitBidAdapter.ViewHolder> {

    private final List<SingleDigitBidItem> itemList;

    public SingleDigitBidAdapter(List<SingleDigitBidItem> itemList) {
        this.itemList = itemList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemSingleDigitBidBinding binding = ItemSingleDigitBidBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.bind(itemList.get(position));
    }

    @Override
    public int getItemCount() {
        return itemList != null ? itemList.size() : 0;
    }

    public List<SingleDigitBidItem> getItemList() {
        return itemList;
    }

    public void clearPoints() {
        if (itemList != null) {
            for (SingleDigitBidItem item : itemList) {
                item.setBidPoint("");
            }
            notifyDataSetChanged();
        }
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        private final ItemSingleDigitBidBinding binding;
        private PointTextWatcher textWatcher;

        public ViewHolder(@NonNull ItemSingleDigitBidBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(SingleDigitBidItem item) {
            binding.digitTextView.setText(item.getDigit());

            if (textWatcher != null) {
                binding.pointsEditText.removeTextChangedListener(textWatcher);
            }

            binding.pointsEditText.setText(item.getBidPoint());

            textWatcher = new PointTextWatcher(item);
            binding.pointsEditText.addTextChangedListener(textWatcher);
        }
    }

    private static class PointTextWatcher implements TextWatcher {
        private final SingleDigitBidItem item;

        public PointTextWatcher(SingleDigitBidItem item) {
            this.item = item;
        }

        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            item.setBidPoint(s != null ? s.toString().trim() : "");
        }

        @Override
        public void afterTextChanged(Editable s) {}
    }
}
