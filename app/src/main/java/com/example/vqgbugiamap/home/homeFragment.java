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

public class homeFragment extends Fragment {

    private RecyclerView rcDataSort;
    private sort_Adapter sortAdapter;

    private RecyclerView rcvHobby;
    private hobby_adapter hobbyAdapter;

    public homeFragment() {

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.home_fragment, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // --- 1. THIẾT LẬP RECYCLERVIEW SORT (Dạng Ngang) ---
        rcDataSort = view.findViewById(R.id.select);
        if (rcDataSort != null) {
            LinearLayoutManager layoutSort = new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false);
            rcDataSort.setLayoutManager(layoutSort);

            sortAdapter = new sort_Adapter(getListSort());
            rcDataSort.setAdapter(sortAdapter);
        }

        rcvHobby = view.findViewById(R.id.activity);
        if (rcvHobby != null) {
            LinearLayoutManager layoutHobby = new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL,false);
            rcvHobby.setLayoutManager(layoutHobby);

            hobbyAdapter = new hobby_adapter(getListHobby());
            rcvHobby.setAdapter(hobbyAdapter);
        }
    }

    // Lấy dữ liệu cho thanh Sort
    private List<sort_item> getListSort() {
        List<sort_item> list = new ArrayList<>();
        list.add(new sort_item("Sở thích"));
        list.add(new sort_item("Chi phí"));
        list.add(new sort_item("Thời gian"));
        return list;
    }

    // Lấy dữ liệu cho danh sách Hobby
    private List<home_hobby_item> getListHobby() {
        List<home_hobby_item> list = new ArrayList<>();
        list.add(new home_hobby_item(R.drawable.act_caycodon, "Check-in Cây đổ", getString(R.string.location)));
        list.add(new home_hobby_item(R.drawable.act_swim, "Tắm suối", getString(R.string.location)));
        list.add(new home_hobby_item(R.drawable.act_treking, "Treking rừng già", getString(R.string.location)));
        return list;
    }
}