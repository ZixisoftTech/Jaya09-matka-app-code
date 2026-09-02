package com.rkkalyan.app.ui.home.fragment.galidisawar.galidisawargamedetail.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.rkkalyan.app.databinding.ItemGaliDisawarBidRowBinding;
import com.rkkalyan.app.ui.home.fragment.galidisawar.galidisawargamedetail.model.GaliDisawarBidItem;

import java.util.List;

public class GaliDisawarBidAdapter extends RecyclerView.Adapter<GaliDisawarBidAdapter.ViewHolder> {

    public interface OnItemDeleteListener {
        void onDeleteClick(int position);
    }

    private final List<GaliDisawarBidItem> itemList;
    private final OnItemDeleteListener deleteListener;

    public GaliDisawarBidAdapter(List<GaliDisawarBidItem> itemList, OnItemDeleteListener deleteListener) {
        this.itemList = itemList;
        this.deleteListener = deleteListener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemGaliDisawarBidRowBinding binding = ItemGaliDisawarBidRowBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        GaliDisawarBidItem item = itemList.get(position);
        holder.binding.digitTextView.setText(item.getDigit());
        holder.binding.pointsTextView.setText(item.getPoints());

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
        final ItemGaliDisawarBidRowBinding binding;

        public ViewHolder(@NonNull ItemGaliDisawarBidRowBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
