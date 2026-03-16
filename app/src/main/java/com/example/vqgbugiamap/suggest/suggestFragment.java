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

public class suggestFragment extends Fragment {

    RecyclerView recycleview;
    ArrayList<suggest_head_item> Head;
    ArrayList<suggest_alb_item> Sug1, Sug2, Sug3, Sug4;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.suggest, container, false);
        recycleview = view.findViewById(R.id.mainSuggest);


        Sug1 = new ArrayList<>();
        Sug2 = new ArrayList<>();
        Sug3 = new ArrayList<>();
        Sug4 = new ArrayList<>();
        Head = new ArrayList<>();

        Sug1.add(new suggest_alb_item(R.drawable.act_caycodon));
        Sug1.add(new suggest_alb_item(R.drawable.act_swim));
        Sug1.add(new suggest_alb_item(R.drawable.act_treking));
        Sug1.add(new suggest_alb_item(R.drawable.act_caycodon));
        Sug1.add(new suggest_alb_item(R.drawable.act_treking));
        Head.add(new suggest_head_item("Treking suối Đắk-Ka và Cây Cô đơn", Sug1));

        Sug2.add(new suggest_alb_item(R.drawable.act_treking));
        Sug2.add(new suggest_alb_item(R.drawable.dv_chimcong));
        Sug2.add(new suggest_alb_item(R.drawable.img_background));
        Sug2.add(new suggest_alb_item(R.drawable.act_treking));
        Sug2.add(new suggest_alb_item(R.drawable.act_treking));
        Head.add(new suggest_head_item("Treking và cắm trại ở Vườn Quốc Gia Bù Gia Mập", Sug2));

        Sug3.add(new suggest_alb_item(R.drawable.act_caycodon));
        Sug3.add(new suggest_alb_item(R.drawable.dv_huusao));
        Sug3.add(new suggest_alb_item(R.drawable.dv_chimcong));
        Sug3.add(new suggest_alb_item(R.drawable.dv_galoitrang));
        Head.add(new suggest_head_item("Treking suối Đắk-Ka và Ngắm thú", Sug3));

        Sug4.add(new suggest_alb_item(R.drawable.dv_galoitrang));
        Sug4.add(new suggest_alb_item(R.drawable.dv_chimcuxanh));
        Sug4.add(new suggest_alb_item(R.drawable.dv_culinho));
        Sug4.add(new suggest_alb_item(R.drawable.dv_dieuhoa));
        Head.add(new suggest_head_item("Tham quan trạm cứu hộ", Sug4));


        if (recycleview != null) {
            // LayoutManager cho RecyclerView CHÍNH (dọc)
            recycleview.setLayoutManager(new LinearLayoutManager(getContext()));

            // Thiết lập Adapter
            suggest_Head_Adapter adapter = new suggest_Head_Adapter(Head, getContext());
            recycleview.setAdapter(adapter);
        }

        return view;
    }
}



