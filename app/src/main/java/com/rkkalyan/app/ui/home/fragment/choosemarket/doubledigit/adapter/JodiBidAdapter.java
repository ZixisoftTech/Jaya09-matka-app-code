package com.rkkalyan.app.ui.home.fragment.choosemarket.doubledigit.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.rkkalyan.app.databinding.ItemJodiBidRowBinding;
import com.rkkalyan.app.ui.home.fragment.choosemarket.doubledigit.model.JodiBidItem;

import java.util.List;

public class JodiBidAdapter extends RecyclerView.Adapter<JodiBidAdapter.ViewHolder> {

    public interface OnItemDeleteListener {
        void onDeleteClick(int position);
    }

    private final List<JodiBidItem> itemList;
    private final OnItemDeleteListener deleteListener;

    public JodiBidAdapter(List<JodiBidItem> itemList, OnItemDeleteListener deleteListener) {
        this.itemList = itemList;
        this.deleteListener = deleteListener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemJodiBidRowBinding binding = ItemJodiBidRowBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        JodiBidItem item = itemList.get(position);
        holder.binding.jodiDigitTextView.setText(item.getJodiDigit());
        holder.binding.pointsTextView.setText(item.getPoints());
        holder.binding.gameTypeTextView.setText(item.getGameType());

        holder.binding.deleteImageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int adapterPos = holder.getAdapterPosition();
                if (adapterPos != RecyclerView.NO_POSITION && deleteListener != null) {
                    deleteListener.onDeleteClick(adapterPos);
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return itemList != null ? itemList.size() : 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        final ItemJodiBidRowBinding binding;

        public ViewHolder(@NonNull ItemJodiBidRowBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
