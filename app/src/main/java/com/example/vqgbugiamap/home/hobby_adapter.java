package com.example.vqgbugiamap.home;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.vqgbugiamap.R;

import java.util.List;

public class hobby_adapter extends RecyclerView.Adapter<hobby_adapter.hobbyViewHolder> {

    private final List<home_hobby_item> mListHobby;

    public hobby_adapter(List<home_hobby_item> mListHobby) {this.mListHobby = mListHobby;}

    @NonNull
    @Override
    public hobbyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.home_item_hobby, parent, false);
        return new hobbyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull hobbyViewHolder holder, int position) {
    home_hobby_item hobby = mListHobby.get(position);
    if (hobby == null) {
        return;
    }

    holder.imgHobby.setImageResource(hobby.getResourced());
    holder.tvHobby.setText(hobby.getActId());
    holder.tvLocation.setText(hobby.getLocationId());
    }

    @Override
    public int getItemCount() {
        if (mListHobby !=null) {
            return mListHobby.size();
        }
        return 0;
    }

    public static class hobbyViewHolder extends RecyclerView.ViewHolder {

        private com.google.android.material.imageview.ShapeableImageView imgHobby;
        private TextView tvHobby;
        private TextView tvLocation;

        public hobbyViewHolder(@NonNull View itemView) {
            super(itemView);
            imgHobby = itemView.findViewById(R.id.act1);
            tvHobby = itemView.findViewById(R.id.tvact);
            tvLocation = itemView.findViewById(R.id.location);
        }
    }


}
