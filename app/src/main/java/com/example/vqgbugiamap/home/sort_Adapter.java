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

    private final List<sort_item> mListSort;

    public sort_Adapter(List<sort_item> mListSort) {
        this.mListSort = mListSort;
    }

    @NonNull
    @Override
    public SortViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.home_item_sort, parent, false);
        return new SortViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SortViewHolder holder, int position) {
        sort_item ListSort = mListSort.get(position);
        if (ListSort == null) {
            return;
        }

        holder.tvSort.setText(ListSort.getName());
    }

    @Override
    public int getItemCount() {
        if (mListSort != null) {
            return mListSort.size();
        }
        return 0;
    }

    public class SortViewHolder extends RecyclerView.ViewHolder {
        private TextView tvSort;

        public SortViewHolder(@NonNull View itemView) {
            super(itemView);
            tvSort=itemView.findViewById(R.id.view_sort);
        }
    }


}




