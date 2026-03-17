package com.example.vqgbugiamap.suggest;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.vqgbugiamap.R;

import java.util.ArrayList;

/**
 * Fragment trang Gợi Ý - Hiển thị các lịch trình tham quan được đề xuất
 * Cấu trúc: RecyclerView dọc chứa các section
 * Mỗi section gồm: Tiêu đề (gradient xanh) + Hàng ảnh ngang (album)
 */
public class suggestFragment extends Fragment {

    // RecyclerView chính - chứa danh sách các section gợi ý
    RecyclerView recycleview;

    // Danh sách các section tiêu đề + album ảnh
    ArrayList<suggest_head_item> Head;

    // Danh sách ảnh cho từng section gợi ý
    ArrayList<suggest_alb_item> Sug1, Sug2, Sug3, Sug4;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        // Inflate layout trang gợi ý
        View view = inflater.inflate(R.layout.suggest, container, false);
        recycleview = view.findViewById(R.id.mainSuggest);

        // Khởi tạo các danh sách rỗng
        Sug1 = new ArrayList<>();
        Sug2 = new ArrayList<>();
        Sug3 = new ArrayList<>();
        Sug4 = new ArrayList<>();
        Head = new ArrayList<>();

        // === GỢI Ý 1: Treking suối Đắk-Ka và Cây Cô đơn ===
        Sug1.add(new suggest_alb_item(R.drawable.act_caycodon));   // Ảnh cây cô đơn
        Sug1.add(new suggest_alb_item(R.drawable.act_swim));       // Ảnh tắm suối
        Sug1.add(new suggest_alb_item(R.drawable.act_treking));    // Ảnh treking
        Sug1.add(new suggest_alb_item(R.drawable.act_caycodon));   // Ảnh cây cô đơn (góc khác)
        Sug1.add(new suggest_alb_item(R.drawable.act_treking));    // Ảnh treking (góc khác)
        Head.add(new suggest_head_item("Treking suối Đắk-Ka và Cây Cô đơn", Sug1));

        // === GỢI Ý 2: Treking và cắm trại ở VQG Bù Gia Mập ===
        Sug2.add(new suggest_alb_item(R.drawable.act_treking));
        Sug2.add(new suggest_alb_item(R.drawable.dv_chimcong));
        Sug2.add(new suggest_alb_item(R.drawable.img_background));
        Sug2.add(new suggest_alb_item(R.drawable.act_treking));
        Sug2.add(new suggest_alb_item(R.drawable.act_treking));
        Head.add(new suggest_head_item("Treking và cắm trại ở Vườn Quốc Gia Bù Gia Mập", Sug2));

        // === GỢI Ý 3: Treking suối Đắk-Ka và Ngắm thú ===
        Sug3.add(new suggest_alb_item(R.drawable.act_caycodon));
        Sug3.add(new suggest_alb_item(R.drawable.dv_huusao));      // Hưu sao
        Sug3.add(new suggest_alb_item(R.drawable.dv_chimcong));    // Chim công
        Sug3.add(new suggest_alb_item(R.drawable.dv_galoitrang));  // Gà lôi trắng
        Head.add(new suggest_head_item("Treking suối Đắk-Ka và Ngắm thú", Sug3));

        // === GỢI Ý 4: Tham quan trạm cứu hộ ===
        Sug4.add(new suggest_alb_item(R.drawable.dv_galoitrang));
        Sug4.add(new suggest_alb_item(R.drawable.dv_chimcuxanh));  // Chim cu xanh
        Sug4.add(new suggest_alb_item(R.drawable.dv_culinho));     // Culi nhỏ
        Sug4.add(new suggest_alb_item(R.drawable.dv_dieuhoa));     // Diều hoa
        Head.add(new suggest_head_item("Tham quan trạm cứu hộ", Sug4));

        // === Thiết lập RecyclerView ===
        if (recycleview != null) {
            // LayoutManager dọc cho RecyclerView CHÍNH
            recycleview.setLayoutManager(new LinearLayoutManager(getContext()));

            // Gán Adapter để hiển thị danh sách gợi ý
            suggest_Head_Adapter adapter = new suggest_Head_Adapter(Head, getContext());
            recycleview.setAdapter(adapter);
        }

        return view;
    }
}
