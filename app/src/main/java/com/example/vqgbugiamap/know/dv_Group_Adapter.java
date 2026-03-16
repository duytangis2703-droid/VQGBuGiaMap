package com.example.vqgbugiamap.know;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.vqgbugiamap.R;

import java.util.List;

public class dv_Group_Adapter extends RecyclerView.Adapter<dv_Group_Adapter.ViewHolder> {
    List<dv_group> mListDvGroup;
    Context context;

    public dv_Group_Adapter(List<dv_group> mListDvGroup, Context context) {
        this.mListDvGroup = mListDvGroup;
        this.context = context;
    }

    @NonNull
    @Override
    public dv_Group_Adapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
//        View view = LayoutInflater.from(context).inflate(R.layout.know_item_dv_layout, parent,false);
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.know_item_dv_layout, parent, false);
        return new dv_Group_Adapter.ViewHolder(view);

    }

//    @Override
//    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
//        if (holder.rcv_inform != null) {
//            holder.tv_dv.setText(String.valueOf(mListDvGroup.get(position).dv_Group));
//        }
//        dv_information_Adapter dv_InformAdapter;
//        dv_InformAdapter = new dv_information_Adapter(mListDvGroup.get(position).mListDvInf, context);
//        holder.rcv_inform.setLayoutManager(new LinearLayoutManager(context, LinearLayoutManager.VERTICAL,false));
//        holder.rcv_inform.setAdapter(dv_InformAdapter);
@Override
public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
    // 1. Kiểm tra xem ViewHolder có giữ View không
    if (holder.rcv_inform == null) {
        Log.e("CRITICAL_ERROR", "KHÔNG TÌM THẤY RecyclerView dv_information trong layout tại vị trí: " + position);
        return; // Thoát ra luôn để không bị crash
    }

    // 2. Lấy dữ liệu an toàn
    dv_group currentItem = mListDvGroup.get(position);
    if (currentItem == null) return;

    // 3. Set text
    if (holder.tv_dv != null) {
        holder.tv_dv.setText(String.valueOf(currentItem.dv_Group));
    }

    // 4. Khởi tạo Adapter con (Kiểm tra list con có null không)
    if (currentItem.mListDvInf != null) {
        dv_information_Adapter adapter = new dv_information_Adapter(currentItem.mListDvInf, context);

        // Dùng context từ view thay vì biến context truyền vào (an toàn hơn)
        LinearLayoutManager layoutManager = new LinearLayoutManager(holder.itemView.getContext(), RecyclerView.VERTICAL, false);

        adapter.notifyDataSetChanged();
        holder.rcv_inform.setLayoutManager(layoutManager);
        holder.rcv_inform.setAdapter(adapter);
    } else {
        Log.e("DATA_ERROR", "List mListDvInf bị null ở vị trí " + position);
    }
}


    @Override
    public int getItemCount() {
        return mListDvGroup.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
       RecyclerView rcv_inform;
       TextView tv_dv;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tv_dv= (TextView) itemView.findViewById(R.id.dv_group1);
            rcv_inform= (RecyclerView) itemView.findViewById(R.id.child_dvGroup);

        }
    }
}

