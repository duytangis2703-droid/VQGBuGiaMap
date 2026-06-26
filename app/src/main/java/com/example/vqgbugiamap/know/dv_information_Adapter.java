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

public class dv_information_Adapter extends RecyclerView.Adapter<dv_information_Adapter.ViewHolder> {

    private List<dv_information> mListDvInformation;
    private Context context;

    public dv_information_Adapter(List<dv_information> mListDvInformation, Context context) {
        this.mListDvInformation = mListDvInformation;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.know_dv_layout, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        dv_information item = mListDvInformation.get(position);

        if (item == null) return;

        // Gán dữ liệu vào View gốc trên danh sách
        Glide.with(holder.itemView.getContext())
                .load(item.getDv_view1())
                .into(holder.imgDv);
        holder.tvGroupName.setText(item.getDv_group1());
        holder.tvAnimalName.setText(item.getDv_tvName());
        holder.tvDescription.setText(item.getTv_DV());

        // BƯỚC 3: Xử lý khi nhấn vào 1 item (Nhấn vào đâu trong khung cũng được)
        holder.itemView.setOnClickListener(v -> {

            // Tạo Dialog (Popup)
            android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(context);

            // Inflate giao diện chi tiết (File XML bạn đã tạo ở Bước 1)
            View dialogView = LayoutInflater.from(context).inflate(R.layout.dialog_detail_sinhvat, null);

            // Ánh xạ các View bên trong cái Popup
            ImageView ivImage = dialogView.findViewById(R.id.iv_detail_image);
            TextView tvName = dialogView.findViewById(R.id.tv_detail_name);
            TextView tvGroup = dialogView.findViewById(R.id.tv_detail_group);
            TextView tvDesc = dialogView.findViewById(R.id.tv_detail_desc);
            Button btnClose = dialogView.findViewById(R.id.btn_close_detail);

            // Đổ dữ liệu của con vật hiện tại vào Popup
            tvName.setText(item.getDv_tvName());
            tvGroup.setText(item.getDv_group1());
            tvDesc.setText(item.getTv_DV());

            // Load ảnh vào ImageView của Popup
            Glide.with(context)
                    .load(item.getDv_view1())
                    .into(ivImage);

            // Tạo và hiển thị Dialog
            android.app.AlertDialog dialog = builder.setView(dialogView).create();

            // Xóa phông nền mặc định để Dialog hiện đẹp hơn (tùy chọn)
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
        return (mListDvInformation != null) ? mListDvInformation.size() : 0;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        ShapeableImageView imgDv;
        TextView tvGroupName, tvAnimalName, tvDescription;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            // Ánh xạ đúng ID từ file know_dv_layout.xml của bạn
            imgDv = itemView.findViewById(R.id.dv_view1);
            tvGroupName = itemView.findViewById(R.id.view_Dvgroup);
            tvAnimalName = itemView.findViewById(R.id.tv_dvName);
            tvDescription = itemView.findViewById(R.id.tv_DV);
        }
    }
}