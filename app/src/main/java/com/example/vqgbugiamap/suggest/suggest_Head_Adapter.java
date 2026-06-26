package com.example.vqgbugiamap.suggest;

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

import java.util.ArrayList;

public class suggest_Head_Adapter extends RecyclerView.Adapter<suggest_Head_Adapter.headViewHolder> {

    private ArrayList<suggest_head_item> mListHead;
    private Context context;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(suggest_head_item item);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    public suggest_Head_Adapter(ArrayList<suggest_head_item> mListHead, Context context) {
        this.mListHead = mListHead;
        this.context = context;
    }

    @NonNull
    @Override
    public headViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Layout suggest_heading_item chứa TextView khung xanh
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.suggest_heading_item, parent, false);
        return new headViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull headViewHolder holder, int position) {
        suggest_head_item item = mListHead.get(position);
        if (item == null) return;

        // --- LẤY TÊN TUYẾN TỪ DATABASE ĐỔ VÀO TEXTVIEW ---
        // Gọi hàm SuggestId() từ class suggest_head_item (Đảm bảo Model trả về ten_tuyen)
        holder.tv_suggest.setText(item.SuggestId());

        // Log để kiểm tra giá trị thực tế trong Logcat
        Log.d("ADAPTER_DEBUG", "Position " + position + " nạp chữ: " + item.SuggestId());

        // --- FIX LỖI PRIVATE ACCESS: Gọi item.AlbList() thay vì item.AlbList ---
        if (item.AlbList() != null) {
            // Khởi tạo Adapter cho danh sách ảnh (Album)
            suggest_alb_Adapter albAdapter = new suggest_alb_Adapter(item.AlbList(), context);
            holder.rv_alb.setLayoutManager(new LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false));
            holder.rv_alb.setAdapter(albAdapter);
        }

        // --- TỐI ƯU CLICK: Click vào TextView màu xanh ---
        holder.tv_suggest.setOnClickListener(v -> {
            Log.d("ADAPTER_CLICK", "Click vao vung xanh: " + item.SuggestId());
            if (listener != null) {
                listener.onItemClick(item);
            }
        });

        // --- TỐI ƯU CLICK: Click vào icon Play (nếu có) ---
        if (holder.btn_play != null) {
            holder.btn_play.setOnClickListener(v -> {
                Log.d("ADAPTER_CLICK", "Click vao nut Play");
                if (listener != null) {
                    listener.onItemClick(item);
                }
            });
        }
    }

    @Override
    public int getItemCount() {
        return (mListHead != null) ? mListHead.size() : 0;
    }

    public static class headViewHolder extends RecyclerView.ViewHolder {
        TextView tv_suggest; // TextView hiển thị tên tuyến (Khung màu xanh)
        RecyclerView rv_alb; // RecyclerView con hiển thị ảnh
        View btn_play;       // Nút chuyển tab (nếu có)

        public headViewHolder(@NonNull View itemView) {
            super(itemView);
            tv_suggest = itemView.findViewById(R.id.list_suggest);
            rv_alb = itemView.findViewById(R.id.alb_suggest);
            // Ánh xạ thêm btn_play nếu layout của bạn có nút này
            // btn_play = itemView.findViewById(R.id.btn_play_suggest);
        }
    }
}