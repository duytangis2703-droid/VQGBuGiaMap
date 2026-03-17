package com.example.vqgbugiamap.suggest;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.vqgbugiamap.R;

import java.util.List;

/**
 * Adapter CHÍNH cho trang Gợi Ý - Hiển thị danh sách các section gợi ý
 * Mỗi section gồm: tiêu đề (gradient xanh) + RecyclerView ảnh ngang
 * Đây là Adapter CHA, bên trong mỗi item có 1 Adapter CON (suggest_alb_Adapter)
 */
public class suggest_Head_Adapter extends RecyclerView.Adapter<suggest_Head_Adapter.headViewHolder> {

    // Danh sách dữ liệu các section gợi ý
    private List<suggest_head_item> mListHead;
    Context context;

    /**
     * Constructor - Nhận danh sách section và context
     * @param mListHead Danh sách các section gợi ý
     * @param context   Context của Activity/Fragment
     */
    public suggest_Head_Adapter(List<suggest_head_item> mListHead, Context context) {
        this.mListHead = mListHead;
        this.context = context;
    }

    public suggest_Head_Adapter(Context context) {
        this.context = context;
    }

    @NonNull
    @Override
    public headViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflate layout 1 section gợi ý từ suggest_heading_item.xml
        // QUAN TRỌNG: dùng parent thay vì null để ConstraintLayout tính đúng kích thước
        View view = LayoutInflater.from(context).inflate(R.layout.suggest_heading_item, parent, false);
        return new headViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull headViewHolder holder, int position) {
        // Gán tiêu đề cho section (ví dụ: "Treking suối Đắk-Ka...")
        holder.tv_suggest.setText(mListHead.get(position).SuggestId());

        // Tạo Adapter CON cho danh sách ảnh album ngang
        suggest_alb_Adapter AlbAdapter;
        AlbAdapter = new suggest_alb_Adapter(mListHead.get(position).AlbList, context);

        // Thiết lập RecyclerView con: cuộn ngang, không đảo ngược
        holder.rv_alb.setLayoutManager(
                new LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false));
        holder.rv_alb.setAdapter(AlbAdapter);
        AlbAdapter.notifyDataSetChanged();  // Thông báo dữ liệu đã sẵn sàng
    }

    @Override
    public int getItemCount() {
        return mListHead.size();
    }

    /**
     * ViewHolder - Giữ tham chiếu đến các view trong 1 section gợi ý
     */
    protected class headViewHolder extends RecyclerView.ViewHolder {
        RecyclerView rv_alb;    // RecyclerView con chứa danh sách ảnh ngang
        TextView tv_suggest;     // Text tiêu đề section

        public headViewHolder(@NonNull View itemView) {
            super(itemView);
            rv_alb = itemView.findViewById(R.id.alb_suggest);       // RecyclerView ảnh
            tv_suggest = itemView.findViewById(R.id.list_suggest);  // Tiêu đề
        }
    }
}
