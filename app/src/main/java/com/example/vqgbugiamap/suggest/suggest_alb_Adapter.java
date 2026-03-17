package com.example.vqgbugiamap.suggest;

import android.content.Context;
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
 * Adapter CON cho danh sách ảnh album ngang trong trang Gợi Ý
 * Mỗi item hiển thị 1 ảnh minh họa trong CardView bo tròn có shadow
 * Adapter này được sử dụng bên trong suggest_Head_Adapter (Adapter CHA)
 */
public class suggest_alb_Adapter extends RecyclerView.Adapter<suggest_alb_Adapter.ViewHolder> {

    // Danh sách ảnh album
    private List<suggest_alb_item> mListAlbSuggest;
    Context context;

    /**
     * Constructor - Nhận danh sách ảnh và context
     * @param mListAlbSuggest Danh sách ảnh cần hiển thị
     * @param context         Context từ Activity/Fragment
     */
    public suggest_alb_Adapter(List<suggest_alb_item> mListAlbSuggest, Context context) {
        this.mListAlbSuggest = mListAlbSuggest;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflate layout 1 ảnh album từ suggest_alb_layout.xml
        // QUAN TRỌNG: dùng parent để layout params được tính đúng
        View view = LayoutInflater.from(context).inflate(R.layout.suggest_alb_layout, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull suggest_alb_Adapter.ViewHolder holder, int position) {
        // Gán ảnh từ dữ liệu (drawable ID) vào ImageView
        holder.albSuggest.setImageResource(mListAlbSuggest.get(position).getAlbID());
    }

    @Override
    public int getItemCount() {
        return mListAlbSuggest.size();
    }

    /**
     * ViewHolder - Giữ tham chiếu đến ShapeableImageView hiển thị ảnh
     */
    protected class ViewHolder extends RecyclerView.ViewHolder {
        // Ảnh album (ShapeableImageView hỗ trợ bo tròn góc)
        com.google.android.material.imageview.ShapeableImageView albSuggest;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            albSuggest = itemView.findViewById(R.id.iv_alb_suggest);  // Ảnh album
        }
    }
}
