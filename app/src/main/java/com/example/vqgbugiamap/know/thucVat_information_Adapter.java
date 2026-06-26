package com.example.vqgbugiamap.know;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.vqgbugiamap.R;
import com.google.android.material.imageview.ShapeableImageView;

import java.util.List;

public class thucVat_information_Adapter extends RecyclerView.Adapter<thucVat_information_Adapter.ViewHolder> {

    private List<thucVat_information> mListThucvatInformation;
    private Context context;

    public thucVat_information_Adapter(List<thucVat_information> mListThucvatInformation, Context context) {
        this.mListThucvatInformation = mListThucvatInformation;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Ánh xạ đúng file layout XML của item thực vật
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.know_thucvat_layout, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        thucVat_information item = mListThucvatInformation.get(position);

        if (item == null) return;

        // Gán dữ liệu vào View - Sử dụng đúng getter từ class thucVat_information
        if (item.getThucvat_view() != null) {
            Glide.with(holder.itemView.getContext())
                    .load(item.getThucvat_view()) // Glide chấp nhận cả Object, String, Uri...
                    .into(holder.thucvat_view);
        }
        holder.view_Thucvat_group.setText(item.getView_Thucvat_group());
        holder.thucVat_name.setText(item.getThucVat_name());
        holder.tv_ThucVat.setText(item.getTv_ThucVat());

        // CẬP NHẬT: Nhấn vào bất cứ đâu trên item để mở Dialog chi tiết
        holder.itemView.setOnClickListener(v -> {

            // Tạo Dialog (Popup)
            android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(context);

            // Inflate giao diện chi tiết (Dùng chung file XML với bên Động vật cho đồng bộ)
            View dialogView = LayoutInflater.from(context).inflate(R.layout.dialog_detail_sinhvat, null);

            // Ánh xạ các View bên trong cái Popup
            ImageView ivImage = dialogView.findViewById(R.id.iv_detail_image);
            TextView tvName = dialogView.findViewById(R.id.tv_detail_name);
            TextView tvGroup = dialogView.findViewById(R.id.tv_detail_group);
            TextView tvDesc = dialogView.findViewById(R.id.tv_detail_desc);
            Button btnClose = dialogView.findViewById(R.id.btn_close_detail);

            // Đổ dữ liệu của thực vật hiện tại vào Popup
            tvName.setText(item.getThucVat_name());
            tvGroup.setText(item.getView_Thucvat_group());
            tvDesc.setText(item.getTv_ThucVat());

            // Load ảnh vào ImageView của Popup
            if (item.getThucvat_view() != null) {
                Glide.with(context)
                        .load(item.getThucvat_view())
                        .into(ivImage);
            }

            // Tạo và hiển thị Dialog
            android.app.AlertDialog dialog = builder.setView(dialogView).create();

            // Xóa phông nền mặc định để bo góc của Dialog hiện ra đẹp hơn
            if (dialog.getWindow() != null) {
                dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
            }

            // Click vào nút đóng thì ẩn Popup
            btnClose.setOnClickListener(view -> dialog.dismiss());

            dialog.show();
        });
    }

    @Override
    public int getItemCount() {
        return (mListThucvatInformation != null) ? mListThucvatInformation.size() : 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ShapeableImageView thucvat_view;
        TextView view_Thucvat_group, thucVat_name, tv_ThucVat;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            // Ánh xạ ID từ file layout
            thucvat_view = itemView.findViewById(R.id.thucVat_view);
            view_Thucvat_group = itemView.findViewById(R.id.view_ThucVat_group);
            thucVat_name = itemView.findViewById(R.id.thucVat_Name);
            tv_ThucVat = itemView.findViewById(R.id.tv_ThucVat);
        }
    }
}