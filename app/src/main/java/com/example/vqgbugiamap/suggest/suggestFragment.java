package com.example.vqgbugiamap.suggest;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.vqgbugiamap.data.Supabaseclient;
import com.example.vqgbugiamap.data.SupabaseAPI;
import com.example.vqgbugiamap.Connection.SharedRouteViewModel;
import com.example.vqgbugiamap.R;
import com.example.vqgbugiamap.Connection.FilterViewModel;
import com.example.vqgbugiamap.data.Tuyen;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class suggestFragment extends Fragment {

    private RecyclerView recycleview;
    private suggest_Head_Adapter adapter;

    // Danh sách gốc chứa dữ liệu thô từ API
    private final ArrayList<suggest_head_item> mListHeadFull = new ArrayList<>();
    // Danh sách thực tế hiển thị trên RecyclerView
    private final ArrayList<suggest_head_item> mListHeadDisplay = new ArrayList<>();

    private FilterViewModel filterViewModel;
    private SharedRouteViewModel sharedRouteViewModel;

    // Lưu trạng thái filter để tái áp dụng khi fetch lại data
    private String currentSothich = "Tất cả", currentThoigian = "Tất cả", currentChiphi = "Tất cả";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.suggest, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // 1. Khởi tạo UI và ViewModels
        recycleview = view.findViewById(R.id.mainSuggest);
        filterViewModel = new ViewModelProvider(requireActivity()).get(FilterViewModel.class);
        sharedRouteViewModel = new ViewModelProvider(requireActivity()).get(SharedRouteViewModel.class);

        // 2. Setup RecyclerView
        adapter = new suggest_Head_Adapter(mListHeadDisplay, getContext());
        recycleview.setLayoutManager(new LinearLayoutManager(getContext()));
        recycleview.setAdapter(adapter);

        // 3. Sự kiện Click Item - ĐÃ FIX LỖI TÊN TUYẾN
        adapter.setOnItemClickListener(item -> {
            if (sharedRouteViewModel != null) {
                // Lấy toàn bộ chuỗi dài (VD: "Suối Đắk Ka - Thác Lưu Ly (2 ngày 1 đêm) - 1275000 VNĐ")
                String fullTitle = item.SuggestId();
                String routeName = fullTitle;

                // Cắt bỏ phần thời gian và giá cả phía sau (bắt đầu từ dấu cách và ngoặc đơn " (")
                if (fullTitle.contains(" (")) {
                    // Cắt chuỗi và DÙNG .TRIM() ĐỂ GỌT SẠCH KHOẢNG TRẮNG THỪA
                    routeName = fullTitle.substring(0, fullTitle.indexOf(" (")).trim();
                }

                // In ra Logcat để kiểm tra tên đã chuẩn 100% chưa
                Log.d("KIEM_TRA_TEN", "Tên tuyến gửi sang Bản đồ: [" + routeName + "]");

                // Tạo một item mới "sạch sẽ" chỉ chứa tên tuyến để gửi sang bản đồ tìm kiếm
                suggest_head_item cleanItem = new suggest_head_item(routeName, new ArrayList<>());
                sharedRouteViewModel.setSelectedRoute(cleanItem);
            }

            // Chuyển sang Tab Bản đồ (Học hỏi/Khám phá)
            BottomNavigationView bottomNav = requireActivity().findViewById(R.id.bottomNavigationView);
            if (bottomNav != null) {
                bottomNav.setSelectedItemId(R.id.learning);
            }
        });

        // 4. Lấy dữ liệu từ API
        fetchDataFromApi();

        // 5. Quan sát bộ lọc (Live Data)
        filterViewModel.filterData.observe(getViewLifecycleOwner(), filters -> {
            if (filters != null && filters.length >= 3) {
                currentSothich = filters[0];
                currentThoigian = filters[1];
                currentChiphi = filters[2];
                filterSuggestions(currentSothich, currentThoigian, currentChiphi);
            }
        });
    }

    private void fetchDataFromApi() {
        SupabaseAPI supabaseAPI = Supabaseclient.getClient().create(SupabaseAPI.class);
        supabaseAPI.getDanhSachTuyen().enqueue(new Callback<List<Tuyen>>() {

            @Override
            public void onResponse(@NonNull Call<List<Tuyen>> call, @NonNull Response<List<Tuyen>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    mListHeadFull.clear();

                    for (Tuyen tuyen : response.body()) {
                        String name = tuyen.getTen() != null ? tuyen.getTen() : "Không tên";
                        String time = tuyen.getThoiGian() != null ? tuyen.getThoiGian() : "";

                        // Xử lý giá tiền an toàn, tránh lỗi NullPointerException
                        String price = String.valueOf(tuyen.getGiaCa()).replace(".0", "");

                        // Gộp thông tin vào tiêu đề để hiển thị trên danh sách Gợi ý
                        String displayTitle = name + " (" + time + ")";


                        ArrayList<suggest_alb_item> albums = new ArrayList<>();

// Chuyển tên về chữ thường để so sánh cho chính xác, tránh lệch Hoa/Thường từ Database
                        String checkName = name.toLowerCase();

// SỬA LỖI: Các chuỗi so sánh bên trong contains() phải được viết thường toàn bộ
                        if (checkName.contains("suối đắk ka")) {
                            // Tuyến 1: Đắk Ka - Thác Lưu Ly
                            albums.add(new suggest_alb_item(R.drawable.act_duongbuom));
                            albums.add(new suggest_alb_item(R.drawable.act_caycodon));

                            albums.add(new suggest_alb_item(R.drawable.act_viewtrieudo1));
                            albums.add(new suggest_alb_item(R.drawable.act_khubaoton));

                            albums.add(new suggest_alb_item(R.drawable.act_swim));
                            albums.add(new suggest_alb_item(R.drawable.act_khu));
                            albums.add(new suggest_alb_item(R.drawable.act_khubaoton1));
                            albums.add(new suggest_alb_item(R.drawable.act_demluatrai));

                        }
                        else if (checkName.contains("thác đắk manh")) {
                            // Tuyến 2: Khám phá Đắk Mai
                            albums.add(new suggest_alb_item(R.drawable.act_dakmai));
                            albums.add(new suggest_alb_item(R.drawable.act_danhdu));
                            albums.add(new suggest_alb_item(R.drawable.act_treking));
                            albums.add(new suggest_alb_item(R.drawable.act_camping));
                            albums.add(new suggest_alb_item(R.drawable.act_jeepline));
                            albums.add(new suggest_alb_item(R.drawable.act_giengtroi));
                        }
                        else if (checkName.contains("hành trình di sản địa phương")) {
                            // Tuyến 3: Thăm cây di sản
                            albums.add(new suggest_alb_item(R.drawable.tv_mopladep));
                            albums.add(new suggest_alb_item(R.drawable.tv_godo));

                            albums.add(new suggest_alb_item(R.drawable.dv_caymuc));
                            albums.add(new suggest_alb_item(R.drawable.act_khubaoton));
                            albums.add(new suggest_alb_item(R.drawable.act_khubaoton1));
                            albums.add(new suggest_alb_item(R.drawable.act_khubaoton3));
                            albums.add(new suggest_alb_item(R.drawable.tv_hoangdang));
                            albums.add(new suggest_alb_item(R.drawable.tv_rangduoiphung));
                        }
                        else {
                            // Nếu không khớp tên nào, cho 2 cái ảnh mặc định để không bị lủng giao diện
                            albums.add(new suggest_alb_item(R.drawable.act_camping));
                            albums.add(new suggest_alb_item(R.drawable.act_treking));
                        }

                        mListHeadFull.add(new suggest_head_item(displayTitle, albums));
                    }

                    // Áp dụng filter ngay sau khi có data mới
                    filterSuggestions(currentSothich, currentThoigian, currentChiphi);
                } else {
                    Log.e("API_ERROR", "Code: " + response.code());
                }
            }

            @Override
            public void onFailure(@NonNull Call<List<Tuyen>> call, @NonNull Throwable t) {
                Log.e("API_ERROR", "Failure: " + t.getMessage());
            }
        });
    }

    private void filterSuggestions(String sothich, String thoigian, String chiphi) {
        ArrayList<suggest_head_item> filteredList = new ArrayList<>();

        String fSothich = (sothich == null) ? "Tất cả" : sothich;
        String fThoigian = (thoigian == null) ? "Tất cả" : thoigian;
        String fChiphi = (chiphi == null) ? "Tất cả" : chiphi;

        boolean isReset = (fSothich.equals("Sở thích") || fSothich.equals("Tất cả")) &&
                (fThoigian.equals("Thời gian") || fThoigian.equals("Tất cả")) &&
                (fChiphi.equals("Chi phí") || fChiphi.equals("Tất cả"));

        if (isReset) {
            filteredList.addAll(mListHeadFull);
        } else {
            for (suggest_head_item item : mListHeadFull) {
                String content = item.SuggestId().toLowerCase();

                boolean matchSothich = fSothich.equals("Tất cả") || fSothich.equals("Sở thích") ||
                        content.contains(fSothich.toLowerCase());

                boolean matchThoigian = fThoigian.equals("Tất cả") || fThoigian.equals("Thời gian") ||
                        content.contains(fThoigian.toLowerCase());

                boolean matchChiphi = fChiphi.equals("Tất cả") || fChiphi.equals("Chi phí") ||
                        content.contains(fChiphi.toLowerCase());

                if (matchSothich && matchThoigian && matchChiphi) {
                    filteredList.add(item);
                }
            }
        }

        mListHeadDisplay.clear();
        mListHeadDisplay.addAll(filteredList);
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }
}