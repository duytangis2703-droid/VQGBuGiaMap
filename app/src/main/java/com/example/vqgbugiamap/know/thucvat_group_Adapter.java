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

/**
 * Adapter CHA cho trang Kiến Thức - Hiển thị danh sách các NHÓM Thực vật
 */
public class thucvat_group_Adapter extends RecyclerView.Adapter<thucvat_group_Adapter.ViewHolder> {

    // 1. Đã đổi thành danh sách của Thực vật (thucvat_group)
    private List<thucvat_group> mListThucvatGroup;
    private Context context;

    public thucvat_group_Adapter(List<thucvat_group> mListThucvatGroup, Context context) {
        this.mListThucvatGroup = mListThucvatGroup;
        this.context = context;
    }

    @NonNull
    @Override
    public thucvat_group_Adapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // LƯU Ý 1: Kiểm tra lại tên file XML layout này!
        // Mình đang để là know_group_thucvat_layout. Nếu bạn dùng chung file với Động vật thì đổi thành know_group_dv_layout
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.know_group_thucvat_layout, parent, false);
        return new thucvat_group_Adapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        if (holder.rcv_inform == null) return;

        // 2. Lấy dữ liệu nhóm Thực vật
        thucvat_group currentItem = mListThucvatGroup.get(position);
        if (currentItem == null) return;

        // 3. Gán tiêu đề nhóm (Sử dụng hàm getNameGroup() từ class thucvat_group đã fix)
        if (holder.tv_thucvat != null) {
            holder.tv_thucvat.setText(currentItem.getNameGroup());
        }

        // 4. Thiết lập Adapter con (Danh sách các loài thực vật)
        if (currentItem.getmListThucvatInformation() != null) {
            // Đã đổi sang dùng thucVat_information_Adapter
            thucVat_information_Adapter adapter = new thucVat_information_Adapter(currentItem.getmListThucvatInformation(), context);

            LinearLayoutManager layoutManager = new LinearLayoutManager(
                    holder.itemView.getContext(), RecyclerView.VERTICAL, false);

            holder.rcv_inform.setLayoutManager(layoutManager);
            holder.rcv_inform.setAdapter(adapter);

        } else {
            Log.e("DATA_ERROR", "Danh sách loài thực vật bị null ở nhóm " + position);
        }
    }

    @Override
    public int getItemCount() {
        return (mListThucvatGroup != null) ? mListThucvatGroup.size() : 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        RecyclerView rcv_inform;
        TextView tv_thucvat;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            // LƯU Ý 2: Kiểm tra lại ID trong file XML xem có khớp không nhé!
            // Nếu bạn copy từ file động vật qua chưa sửa ID thì đổi chỗ này lại thành R.id.dv_group1 và R.id.child_dvGroup
            tv_thucvat = itemView.findViewById(R.id.thucvat_group);
            rcv_inform = itemView.findViewById(R.id.child_thucvatgroup);
        }
    }
}