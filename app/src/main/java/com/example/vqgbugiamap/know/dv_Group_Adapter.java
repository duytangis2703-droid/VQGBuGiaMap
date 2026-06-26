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
 * Adapter CHA cho trang Kiến Thức - Hiển thị danh sách các NHÓM động vật
 * Mỗi nhóm gồm: tiêu đề nhóm (gradient xanh) + RecyclerView con chứa các thẻ loài
 * Tương tự suggest_Head_Adapter nhưng cho dữ liệu động vật
 */
public class dv_Group_Adapter extends RecyclerView.Adapter<dv_Group_Adapter.ViewHolder> {

    // Danh sách các nhóm động vật
    List<dv_group> mListDvGroup;
    Context context;

    /**
     * Constructor - Nhận danh sách nhóm ĐV và context
     * @param mListDvGroup Danh sách các nhóm động vật
     * @param context      Context từ Activity/Fragment
     */
    public dv_Group_Adapter(List<dv_group> mListDvGroup, Context context) {
        this.mListDvGroup = mListDvGroup;
        this.context = context;
    }

    @NonNull
    @Override
    public dv_Group_Adapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflate layout 1 nhóm ĐV từ know_item_dv_layout.xml
        // Dùng parent.getContext() và parent để layout params được tính đúng
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.know_group_dv_layout, parent, false);
        return new dv_Group_Adapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        // 1. Kiểm tra RecyclerView con có tồn tại không
        if (holder.rcv_inform == null) {
            Log.e("CRITICAL_ERROR", "Không tìm thấy RecyclerView tại vị trí: " + position);
            return; // Thoát để tránh crash
        }

        // 2. Lấy dữ liệu nhóm ĐV tại vị trí hiện tại
        dv_group currentItem = mListDvGroup.get(position);
        if (currentItem == null) return;

        // 3. Gán tiêu đề nhóm (ví dụ: "Quý hiếm nhóm 1")
        if (holder.tv_dv != null) {
            holder.tv_dv.setText(String.valueOf(currentItem.dv_Group));
        }

        // 4. Thiết lập RecyclerView con chứa danh sách loài trong nhóm
        if (currentItem.mListDvInf != null) {
            // Tạo Adapter con cho danh sách loài ĐV
            dv_information_Adapter adapter = new dv_information_Adapter(currentItem.mListDvInf, context);

            // Layout dọc cho danh sách loài
            LinearLayoutManager layoutManager = new LinearLayoutManager(
                    holder.itemView.getContext(), RecyclerView.VERTICAL, false);

            adapter.notifyDataSetChanged();
            holder.rcv_inform.setLayoutManager(layoutManager);
            holder.rcv_inform.setAdapter(adapter);
        } else {
            Log.e("DATA_ERROR", "Danh sách loài bị null ở nhóm " + position);
        }
    }

    @Override
    public int getItemCount() {
        return mListDvGroup.size();
    }

    /**
     * ViewHolder - Giữ tham chiếu đến các view trong 1 nhóm ĐV
     */
    public class ViewHolder extends RecyclerView.ViewHolder {
        RecyclerView rcv_inform;  // RecyclerView con chứa danh sách loài
        TextView tv_dv;           // Tiêu đề nhóm ĐV

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tv_dv = (TextView) itemView.findViewById(R.id.dv_group1);         // Tiêu đề nhóm
            rcv_inform = (RecyclerView) itemView.findViewById(R.id.child_dvGroup); // Danh sách loài
        }
    }
}
