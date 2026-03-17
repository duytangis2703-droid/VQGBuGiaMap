package com.example.vqgbugiamap.home;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.vqgbugiamap.R;

import java.util.List;

/**
 * Adapter cho thanh lọc (Sort) trên trang Khám Phá
 * Hiển thị các nút lọc ngang: Sở thích, Chi phí, Thời gian
 * Mỗi item là 1 nút lọc có viền bo tròn (bg_search)
 */
public class sort_Adapter extends RecyclerView.Adapter<sort_Adapter.SortViewHolder> {

    // Danh sách các tiêu chí lọc
    private final List<sort_item> mListSort;

    /**
     * Constructor - Nhận danh sách tiêu chí lọc
     * @param mListSort Danh sách sort_item cần hiển thị
     */
    public sort_Adapter(List<sort_item> mListSort) {
        this.mListSort = mListSort;
    }

    @NonNull
    @Override
    public SortViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflate layout 1 nút lọc từ home_item_sort.xml
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.home_item_sort, parent, false);
        return new SortViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SortViewHolder holder, int position) {
        // Lấy tiêu chí lọc tại vị trí hiện tại
        sort_item ListSort = mListSort.get(position);
        if (ListSort == null) {
            return; // Bỏ qua nếu null
        }

        // Gán tên tiêu chí lọc vào TextView
        holder.tvSort.setText(ListSort.getName());
    }

    @Override
    public int getItemCount() {
        // Trả về số lượng tiêu chí, kiểm tra null tránh crash
        if (mListSort != null) {
            return mListSort.size();
        }
        return 0;
    }

    /**
     * ViewHolder - Giữ tham chiếu đến TextView hiển thị tên tiêu chí lọc
     */
    public class SortViewHolder extends RecyclerView.ViewHolder {
        private TextView tvSort;  // Text hiển thị tên tiêu chí (ví dụ: "Sở thích")

        public SortViewHolder(@NonNull View itemView) {
            super(itemView);
            tvSort = itemView.findViewById(R.id.view_sort);
        }
    }
}
