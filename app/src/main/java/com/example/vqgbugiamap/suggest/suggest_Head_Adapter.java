package com.example.vqgbugiamap.suggest;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.vqgbugiamap.R;

import java.util.List;

public class suggest_Head_Adapter extends RecyclerView.Adapter<suggest_Head_Adapter.headViewHolder> {
    private List<suggest_head_item > mListHead;
    Context context ;
    public suggest_Head_Adapter(List<suggest_head_item> mListHead, Context context ) {
        this.mListHead = mListHead;
        this.context = context;
    }
    public suggest_Head_Adapter(Context context) {
        this.context = context;
    }
    @NonNull
    @Override
    public headViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.suggest_heading_item,null, false);
        return new headViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull headViewHolder holder, int position) {
            holder.tv_suggest.setText(mListHead.get(position).SuggestId());

            suggest_alb_Adapter AlbAdapter;
            AlbAdapter = new suggest_alb_Adapter(mListHead.get(position).AlbList,context);
            holder.rv_alb.setLayoutManager(new LinearLayoutManager(context,LinearLayoutManager.HORIZONTAL,false));
            holder.rv_alb.setAdapter(AlbAdapter);
            AlbAdapter.notifyDataSetChanged();
    }

    @Override
    public int getItemCount() {
            return mListHead.size();
    }

    protected class headViewHolder extends RecyclerView.ViewHolder {
        RecyclerView rv_alb;
        TextView tv_suggest;
        public headViewHolder(@NonNull View itemView) {
            super(itemView);
            rv_alb=itemView.findViewById(R.id.alb_suggest);
            tv_suggest=itemView.findViewById(R.id.list_suggest);
        }

    }


}
