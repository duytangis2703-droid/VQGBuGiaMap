package com.example.vqgbugiamap.know;

import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.vqgbugiamap.R;
import com.example.vqgbugiamap.suggest.suggest_Head_Adapter;
import com.example.vqgbugiamap.suggest.suggest_head_item;

import java.util.ArrayList;

public class knowFragment extends Fragment {

    RecyclerView DvRecycleView;
    ArrayList<dv_group> DvGroup;
    ArrayList<dv_information> Dv_Nhom_1;
    ArrayList<dv_information> Dv_Nhom_2;
    ArrayList<dv_information> Dv_Nhom_3;
    ArrayList<dv_information> Dv_Nhom_4;

    @Override
    public View onCreateView(@Nullable LayoutInflater inflater,@Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {


        View DvView = inflater.inflate(R.layout.know_fragment, container, false);
        DvRecycleView = DvView.findViewById(R.id.dv_item);



        Dv_Nhom_1 = new ArrayList<>();
        Dv_Nhom_2 = new ArrayList<>();
        Dv_Nhom_3 = new ArrayList<>();
        Dv_Nhom_4 = new ArrayList<>();
        DvGroup = new ArrayList<>();

        Dv_Nhom_1.add(new dv_information(R.drawable.dv_chimcong,
                "Tên:", "Culi Nhỏ",
                "Đặc Điểm","Mắt to tròn",
                "Thức ăn","Côn trùng, Trái cây",
                "Vai trò","Phát tán hạt giống, thức ăn cho loài khác",
                "Sinh sản", "Đẻ 1 đến 2 con"));
        Dv_Nhom_1.add(new dv_information(R.drawable.dv_chimcong,
                "Tên:", "Culi Nhỏ",
                "Đặc Điểm","Mắt to tròn",
                "Thức ăn","Côn trùng, Trái cây",
                "Vai trò","Phát tán hạt giống, thức ăn cho loài khác",
                "Sinh sản", "Đẻ 1 đến 2 con"));
        Dv_Nhom_1.add(new dv_information(R.drawable.dv_chimcong,
                "Tên:", "Culi Nhỏ",
                "Đặc Điểm","Mắt to tròn",
                "Thức ăn","Côn trùng, Trái cây",
                "Vai trò","Phát tán hạt giống, thức ăn cho loài khác",
                "Sinh sản", "Đẻ 1 đến 2 con"));
        Dv_Nhom_1.add(new dv_information(R.drawable.dv_chimcong,
                "Tên:", "Culi Nhỏ",
                "Đặc Điểm","Mắt to tròn",
                "Thức ăn","Côn trùng, Trái cây",
                "Vai trò","Phát tán hạt giống, thức ăn cho loài khác",
                "Sinh sản", "Đẻ 1 đến 2 con"));
        Dv_Nhom_1.add(new dv_information(R.drawable.dv_chimcong,
                "Tên:", "Culi Nhỏ",
                "Đặc Điểm","Mắt to tròn",
                "Thức ăn","Côn trùng, Trái cây",
                "Vai trò","Phát tán hạt giống, thức ăn cho loài khác",
                "Sinh sản", "Đẻ 1 đến 2 con"));
        DvGroup.add(new dv_group("Quý hiểm nhóm 1", Dv_Nhom_1));

        if (DvRecycleView != null) {
            // LayoutManager cho RecyclerView CHÍNH (dọc)
            DvRecycleView.setLayoutManager(new LinearLayoutManager(getContext()));

            // Thiết lập Adapter
            dv_Group_Adapter dv_Group_Adapter = new dv_Group_Adapter(DvGroup, getContext());
            DvRecycleView.setAdapter(dv_Group_Adapter);
        }

        return DvView;


    }
}