package com.example.vqgbugiamap.suggest;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import com.example.vqgbugiamap.FullImageAdapter;
import com.example.vqgbugiamap.R;
import java.util.List;

public class suggest_alb_Adapter extends RecyclerView.Adapter<suggest_alb_Adapter.ViewHolder> {

    private List<suggest_alb_item> mListAlbSuggest;
    private Context context;

    public suggest_alb_Adapter(List<suggest_alb_item> mListAlbSuggest, Context context) {
        this.mListAlbSuggest = mListAlbSuggest;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.suggest_alb_layout, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull suggest_alb_Adapter.ViewHolder holder, int position) {
        suggest_alb_item item = mListAlbSuggest.get(position);
        holder.albSuggest.setImageResource(item.getHinh());

        // Xử lý sự kiện click để xem ảnh FULL màn hình và lướt trái/phải
        holder.albSuggest.setOnClickListener(v -> {
            // 1. Tạo một Dialog hiện ảnh Fullscreen
            Dialog dialog = new Dialog(context, android.R.style.Theme_Black_NoTitleBar_Fullscreen);
            dialog.setContentView(R.layout.dialog_full_image);
            // 2. Ánh xạ ViewPager2 (Đảm bảo ID trong XML là viewPagerFull và là ViewPager2)
            ViewPager2 viewPagerFull = dialog.findViewById(R.id.viewPagerFull);

            if (viewPagerFull != null) {
                // 3. Thiết lập Adapter cho ViewPager để lướt ảnh
                // Truyền thêm sự kiện click để đóng dialog khi chạm vào ảnh
                FullImageAdapter fullAdapter = new FullImageAdapter(mListAlbSuggest, v1 -> dialog.dismiss());
                viewPagerFull.setAdapter(fullAdapter);

                // 4. Nhảy đến đúng tấm ảnh người dùng vừa nhấn
                viewPagerFull.setCurrentItem(position, false);

                dialog.show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return mListAlbSuggest != null ? mListAlbSuggest.size() : 0;
    }

    protected class ViewHolder extends RecyclerView.ViewHolder {
        com.google.android.material.imageview.ShapeableImageView albSuggest;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            albSuggest = itemView.findViewById(R.id.iv_alb_suggest);
        }
    }
}