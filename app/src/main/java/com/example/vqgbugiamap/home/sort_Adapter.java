package com.example.vqgbugiamap.home;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.vqgbugiamap.R;

import java.util.List;

public class sort_Adapter extends RecyclerView.Adapter<sort_Adapter.SortViewHolder> {

    private List<sort_item> mListSort;
    private OnSortItemClickListener listener;

    // Interface để Fragment lắng nghe sự kiện click
    public interface OnSortItemClickListener {
        void onSortClick(View view, sort_item item);
    }

    // Constructor cập nhật để nhận listener
    public sort_Adapter(List<sort_item> mListSort, OnSortItemClickListener listener) {
        this.mListSort = mListSort;
        this.listener = listener;
    }

    @NonNull
    @Override
    public SortViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.home_item_sort, parent, false);
        return new SortViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SortViewHolder holder, int position) {
        sort_item item = mListSort.get(position);
        if (item == null) return;

        holder.tvSortName.setText(item.getTitle());

        // Bắt sự kiện click vào toàn bộ item
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onSortClick(v, item);
            }
        });
    }

    @Override
    public int getItemCount() {
        return mListSort != null ? mListSort.size() : 0;
    }

    public static class SortViewHolder extends RecyclerView.ViewHolder {
        private TextView tvSortName;

        public SortViewHolder(@NonNull View itemView) {
            super(itemView);
            // Kiểm tra ID này phải khớp với TextView trong file home_item_sort.xml
            tvSortName = itemView.findViewById(R.id.view_sort);
        }
    }
}