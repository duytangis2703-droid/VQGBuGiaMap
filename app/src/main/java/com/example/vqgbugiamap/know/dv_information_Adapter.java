package com.example.vqgbugiamap.know;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;

import androidx.recyclerview.widget.RecyclerView;

import com.example.vqgbugiamap.R;


import org.w3c.dom.Text;

import java.util.List;

public class dv_information_Adapter extends RecyclerView.Adapter<dv_information_Adapter.ViewHolder> {
    List<dv_information> mListDvInformation;
    Context context;

    public dv_information_Adapter(List<dv_information> mListDvInformation, Context context) {
        this.mListDvInformation = mListDvInformation;
        this.context = context;
    }

    @NonNull
    @Override
    public dv_information_Adapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
//        View view = LayoutInflater.from(context).inflate(R.layout.know_dv_layout, parent,false);
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.know_dv_layout, parent, false);
        return new ViewHolder(view);

    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.imgDv.setImageResource(mListDvInformation.get(position).dv_view);
    holder.Dv_name.setText(mListDvInformation.get(position).dv_name);
    holder.Dv_name_text.setText(mListDvInformation.get(position).dv_name_text);
    holder.Dv_feature.setText(mListDvInformation.get(position).dv_features);
    holder.Dv_feature_text.setText(mListDvInformation.get(position).dv_features_text);
    holder.Dv_feeding.setText(mListDvInformation.get(position).dv_feeding);
    holder.Dv_feeding_text.setText(mListDvInformation.get(position).dv_feeding_text);
    holder.Dv_role.setText(mListDvInformation.get(position).dv_role);
    holder.Dv_role_text.setText(mListDvInformation.get(position).dv_role_text);
    holder.Dv_bonding.setText(mListDvInformation.get(position).dv_bonding);
    holder.Dv_bonding_text.setText(mListDvInformation.get(position).dv_bonding_text);
    }

    @Override
    public int getItemCount() {
        return mListDvInformation.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        com.google.android.material.imageview.ShapeableImageView imgDv;
        TextView Dv_name;
        TextView Dv_name_text;
        TextView Dv_feature;
        TextView Dv_feature_text;
        TextView Dv_feeding;
        TextView Dv_feeding_text;
        TextView Dv_role;
        TextView Dv_role_text;
        TextView Dv_bonding;
        TextView Dv_bonding_text;


        public ViewHolder(@NonNull View itemView) {
            super(itemView);
             imgDv = itemView.findViewById(R.id.dv_view1);
            Dv_name = itemView.findViewById(R.id.dv_name);
            Dv_name_text = itemView.findViewById(R.id.dv_name_text);
            Dv_feature = itemView.findViewById(R.id.dv_features);
            Dv_feature_text = itemView.findViewById(R.id.dv_feature_text);
            Dv_feeding = itemView.findViewById(R.id.dv_feeding);
            Dv_feeding_text = itemView.findViewById(R.id.dv_feeding_text);
            Dv_role = itemView.findViewById(R.id.dv_role);
            Dv_role_text = itemView.findViewById(R.id.dv_role_text);
            Dv_bonding = itemView.findViewById(R.id.dv_bonding);
            Dv_bonding_text = itemView.findViewById(R.id.dv_bonding_text);
        }
    }
}
