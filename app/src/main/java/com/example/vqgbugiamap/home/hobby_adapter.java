package com.example.vqgbugiamap.home;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import com.bumptech.glide.Glide; // Thư viện tải ảnh
import com.example.vqgbugiamap.R;
import com.example.vqgbugiamap.FullImageAdapter;
import com.google.android.material.imageview.ShapeableImageView;

import java.util.List;

public class hobby_adapter extends RecyclerView.Adapter<hobby_adapter.hobbyViewHolder> {

    private List<home_hobby_item> mListHobby;

    public hobby_adapter(List<home_hobby_item> mListHobby) {
        this.mListHobby = mListHobby;
    }

    @NonNull
    @Override
    public hobbyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.home_item_hobby, parent, false);
        return new hobbyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull hobbyViewHolder holder, int position) {
        home_hobby_item hobby = mListHobby.get(position);
        if (hobby == null) return;

        // ==========================================
        // 1. GÁN DỮ LIỆU VĂN BẢN (TEXT)
        // ==========================================
        // Kiểm tra xem tên điểm (từ Supabase) có tồn tại không. Nếu có dùng nó, nếu không dùng ActId (từ Local)
        String tenHienThi = (hobby.getTen_diem() != null) ? hobby.getTen_diem() : hobby.getActId();
        holder.tvHobby.setText(tenHienThi);

        // LocationId (Nếu Supabase không có trường này, nó sẽ null, nên cần kiểm tra để tránh lỗi)
        String locationHienThi = (hobby.getLocationId() != null) ? hobby.getLocationId() : "";
        holder.tvLocation.setText(locationHienThi);


        // ==========================================
        // 2. GÁN DỮ LIỆU HÌNH ẢNH (IMAGE)
        // ==========================================
        String hinhOnline = hobby.getHinh_online();
        if (hinhOnline != null && !hinhOnline.isEmpty()) {
            // Nếu có đường link Supabase -> Dùng Glide tải ảnh từ Internet
            Glide.with(holder.itemView.getContext())
                    .load(hinhOnline)
                    // .placeholder(R.drawable.ic_loading) // Bạn có thể thêm ảnh hiển thị lúc đang chờ tải
                    .into(holder.imgHobby);
        } else {
            // Nếu không có link -> Lấy ảnh cục bộ như cũ
            holder.imgHobby.setImageResource(hobby.getResourced());
        }


        // ==========================================
        // 3. XỬ LÝ SỰ KIỆN CLICK MỞ FULL MÀN HÌNH
        // ==========================================
        holder.imgHobby.setOnClickListener(v -> {
            Dialog dialog = new Dialog(v.getContext(), android.R.style.Theme_Black_NoTitleBar_Fullscreen);
            dialog.setContentView(R.layout.dialog_full_image);

            ViewPager2 viewPagerFull = dialog.findViewById(R.id.viewPagerFull);

            if (viewPagerFull != null) {
                FullImageAdapter fullAdapter = new FullImageAdapter(mListHobby, v1 -> dialog.dismiss());
                viewPagerFull.setAdapter(fullAdapter);
                viewPagerFull.setCurrentItem(position, false);
                dialog.show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return mListHobby != null ? mListHobby.size() : 0;
    }

    @SuppressLint("NotifyDataSetChanged")
    public void updateList(List<home_hobby_item> newList) {
        this.mListHobby = newList;
        notifyDataSetChanged();
    }

    public static class hobbyViewHolder extends RecyclerView.ViewHolder {
        private ShapeableImageView imgHobby;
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