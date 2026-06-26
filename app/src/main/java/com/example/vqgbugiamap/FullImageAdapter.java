package com.example.vqgbugiamap;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide; // IMPORT GLIDE ĐỂ TẢI ẢNH MẠNG

import java.util.ArrayList;
import java.util.List;

public class FullImageAdapter extends RecyclerView.Adapter<FullImageAdapter.ViewHolder> {

    // ĐỔI SANG DÙNG Lits<Object> ĐỂ CHỨA ĐƯỢC CẢ INTEGER (ảnh offline) VÀ STRING (link online)
    private List<Object> mImages = new ArrayList<>();
    private View.OnClickListener clickListener;

    // Constructor dùng chung cho mọi loại Item
    public <T> FullImageAdapter(List<T> mList, View.OnClickListener clickListener) {
        this.clickListener = clickListener;

        if (mList == null) return;

        for (Object item : mList) {
            // 1. Nếu là ảnh trong Album Gợi Ý
            if (item instanceof com.example.vqgbugiamap.suggest.suggest_alb_item) {
                mImages.add(((com.example.vqgbugiamap.suggest.suggest_alb_item) item).getHinh());
            }
            // 2. Nếu là ảnh trong Home / Hobby
            else if (item instanceof com.example.vqgbugiamap.home.home_hobby_item) {
                com.example.vqgbugiamap.home.home_hobby_item hobbyItem = (com.example.vqgbugiamap.home.home_hobby_item) item;

                // KIỂM TRA: CÓ LINK MẠNG THÌ LƯU LINK, KHÔNG CÓ THÌ LƯU ẢNH ID OFFLINE
                String hinhOnline = hobbyItem.getHinh_online();
                if (hinhOnline != null && !hinhOnline.isEmpty()) {
                    mImages.add(hinhOnline); // Thêm dạng String (URL)
                } else {
                    mImages.add(hobbyItem.getResourced()); // Thêm dạng Integer (R.drawable...)
                }
            }
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ImageView imageView = new ImageView(parent.getContext());
        imageView.setLayoutParams(new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT));
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        return new ViewHolder(imageView);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Object imageObj = mImages.get(position);

        // NẾU LÀ ĐƯỜNG LINK (STRING) -> DÙNG GLIDE TẢI MẠNG
        if (imageObj instanceof String) {
            Glide.with(holder.imageView.getContext())
                    .load((String) imageObj)
                    .into(holder.imageView);
        }
        // NẾU LÀ SỐ (INTEGER) -> DÙNG SET_IMAGE_RESOURCE CŨ
        else if (imageObj instanceof Integer) {
            holder.imageView.setImageResource((Integer) imageObj);
        }

        holder.imageView.setOnClickListener(clickListener);
    }

    @Override
    public int getItemCount() { return mImages.size(); }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        ViewHolder(View v) { super(v); imageView = (ImageView) v; }
    }
}