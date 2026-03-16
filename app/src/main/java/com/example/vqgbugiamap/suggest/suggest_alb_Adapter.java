package com.example.vqgbugiamap.suggest;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.vqgbugiamap.R;

import java.util.List;

public class suggest_alb_Adapter extends RecyclerView.Adapter<suggest_alb_Adapter.ViewHolder> {
    private List<suggest_alb_item> mListAlbSuggest;
    Context context ;

    public suggest_alb_Adapter(List<suggest_alb_item > mListAlbSuggest, Context context) {
        this.mListAlbSuggest = mListAlbSuggest;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.suggest_alb_layout,null, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull suggest_alb_Adapter.ViewHolder holder, int position) {
        holder.albSuggest.setImageResource(mListAlbSuggest.get(position).getAlbID());

    }

    @Override
    public int getItemCount() {
            return mListAlbSuggest.size();
    }

    protected class ViewHolder extends RecyclerView.ViewHolder {
        com.google.android.material.imageview.ShapeableImageView albSuggest;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            albSuggest = itemView.findViewById(R.id.iv_alb_suggest);
        }

    }


}
