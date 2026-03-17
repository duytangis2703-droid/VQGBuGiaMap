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

/**
 * Adapter cho danh sách hoạt động (Hobby) trên trang Khám Phá
 * Mỗi item hiển thị: ảnh hoạt động + tên hoạt động + địa điểm
 * Sử dụng ViewHolder pattern để tối ưu hiệu năng cuộn danh sách
 */
public class hobby_adapter extends RecyclerView.Adapter<hobby_adapter.hobbyViewHolder> {

    // Danh sách dữ liệu hoạt động
    private final List<home_hobby_item> mListHobby;

    /**
     * Constructor - Nhận danh sách hoạt động
     * @param mListHobby Danh sách các hoạt động cần hiển thị
     */
    public hobby_adapter(List<home_hobby_item> mListHobby) {
        this.mListHobby = mListHobby;
    }

    @NonNull
    @Override
    public hobbyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflate layout của 1 item hoạt động từ home_item_hobby.xml
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.home_item_hobby, parent, false);
        return new hobbyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull hobbyViewHolder holder, int position) {
        // Lấy dữ liệu hoạt động tại vị trí hiện tại
        home_hobby_item hobby = mListHobby.get(position);
        if (hobby == null) {
            return; // Bỏ qua nếu dữ liệu null
        }

        // Gán dữ liệu vào các view
        holder.imgHobby.setImageResource(hobby.getResourced());     // Ảnh hoạt động
        holder.tvHobby.setText(hobby.getActId());                    // Tên hoạt động
        holder.tvLocation.setText(hobby.getLocationId());            // Địa điểm
    }

    @Override
    public int getItemCount() {
        // Trả về số lượng hoạt động, kiểm tra null tránh crash
        if (mListHobby != null) {
            return mListHobby.size();
        }
        return 0;
    }

    /**
     * ViewHolder - Giữ tham chiếu đến các view trong 1 item hoạt động
     * Tránh phải gọi findViewById nhiều lần (tối ưu hiệu năng)
     */
    public static class hobbyViewHolder extends RecyclerView.ViewHolder {

        // Ảnh hoạt động (ShapeableImageView hỗ trợ bo tròn góc)
        private com.google.android.material.imageview.ShapeableImageView imgHobby;
        // Tên hoạt động
        private TextView tvHobby;
        // Địa điểm
        private TextView tvLocation;

        public hobbyViewHolder(@NonNull View itemView) {
            super(itemView);
            imgHobby = itemView.findViewById(R.id.act1);       // Ảnh
            tvHobby = itemView.findViewById(R.id.tvact);       // Tên
            tvLocation = itemView.findViewById(R.id.location); // Địa điểm
        }
    }
}
