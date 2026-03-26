package com.example.vqgbugiamap.home;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.vqgbugiamap.R;

import java.util.ArrayList;
import java.util.List;

/**
 * Fragment trang Khám Phá (Home) - Trang chính khi mở app
 * Hiển thị:
 * 1. Lời chào người dùng + slogan
 * 2. Thanh tìm kiếm
 * 3. Thanh lọc ngang (Sort): Sở thích, Chi phí, Thời gian
 * 4. Danh sách hoạt động phổ biến (Hobby): Ảnh + tên + địa điểm
 */
public class homeFragment extends Fragment {

    // RecyclerView cho thanh lọc (Sort) - hiển thị ngang
    private RecyclerView rcDataSort;
    private sort_Adapter sortAdapter;

    // RecyclerView cho danh sách hoạt động (Hobby) - hiển thị ngang
    private RecyclerView rcvHobby;
    private hobby_adapter hobbyAdapter;

    // Constructor rỗng bắt buộc cho Fragment
    public homeFragment() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate layout trang khám phá
        return inflater.inflate(R.layout.home_fragment, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // === 1. THIẾT LẬP RECYCLERVIEW SORT (Thanh lọc ngang) ===
        rcDataSort = view.findViewById(R.id.select);
        if (rcDataSort != null) {
            // Layout ngang cho thanh lọc
            LinearLayoutManager layoutSort = new LinearLayoutManager(
                    getContext(), LinearLayoutManager.HORIZONTAL, false);
            rcDataSort.setLayoutManager(layoutSort);

            // Gán dữ liệu cho thanh lọc
            sortAdapter = new sort_Adapter(getListSort());
            rcDataSort.setAdapter(sortAdapter);
        }

        // === 2. THIẾT LẬP RECYCLERVIEW HOBBY (Danh sách hoạt động ngang) ===
        rcvHobby = view.findViewById(R.id.activity);
        if (rcvHobby != null) {
            // Layout ngang cho danh sách hoạt động
            LinearLayoutManager layoutHobby = new LinearLayoutManager(
                    getContext(), LinearLayoutManager.HORIZONTAL, false);
            rcvHobby.setLayoutManager(layoutHobby);

            // Gán dữ liệu cho danh sách hoạt động
            hobbyAdapter = new hobby_adapter(getListHobby());
            rcvHobby.setAdapter(hobbyAdapter);
        }
    }

    /**
     * Tạo danh sách các tiêu chí lọc
     * @return Danh sách sort_item: Sở thích, Chi phí, Thời gian
     */
    private List<sort_item> getListSort() {
        List<sort_item> list = new ArrayList<>();
        list.add(new sort_item("Sở thích"));     // Lọc theo sở thích
        list.add(new sort_item("Chi phí"));       // Lọc theo chi phí
        list.add(new sort_item("Thời gian"));     // Lọc theo thời gian
        return list;
    }

    /**
     * Tạo danh sách các hoạt động phổ biến tại VQG Bù Gia Mập
     * Mỗi hoạt động gồm: ảnh, tên hoạt động, địa điểm
     * @return Danh sách home_hobby_item
     */
    private List<home_hobby_item> getListHobby() {
        List<home_hobby_item> list = new ArrayList<>();
        list.add(new home_hobby_item(R.drawable.act_caycodon, "Check-in Cây đổ", getString(R.string.location)));
        list.add(new home_hobby_item(R.drawable.act_swim, "Tắm suối", getString(R.string.location)));
        list.add(new home_hobby_item(R.drawable.act_treking, "Treking rừng già", getString(R.string.location)));
        return list;
    }


}