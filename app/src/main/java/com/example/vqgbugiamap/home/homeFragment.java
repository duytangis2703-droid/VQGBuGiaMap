package com.example.vqgbugiamap.home;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.appcompat.widget.PopupMenu;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.vqgbugiamap.R;
import com.example.vqgbugiamap.Connection.FilterViewModel;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import com.example.vqgbugiamap.data.SupabaseAPI;
import com.example.vqgbugiamap.data.Supabaseclient;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class homeFragment extends Fragment {

    private RecyclerView rcvHobby, rcvSelect;
    private hobby_adapter hobbyAdapter;
    private sort_Adapter sortAdapter;
    private List<home_hobby_item> mListHobbyFull;
    private List<sort_item> listSort;

    // Danh sách lưu dữ liệu động lấy từ các cột của Supabase để đổ vào Popup Menu
    private List<String> listDataSothich = new ArrayList<>();
    private List<String> listDataThoigian = new ArrayList<>();
    private List<String> listDataChiphi = new ArrayList<>();

    private FilterViewModel filterViewModel;

    private String selectedSothich = "";
    private String selectedThoigian = "";
    private String selectedChiphi = "";

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.home_fragment, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        filterViewModel = new ViewModelProvider(requireActivity()).get(FilterViewModel.class);

        // --- KHỞI TẠO THANH SORT ---
        rcvSelect = view.findViewById(R.id.select);
        listSort = new ArrayList<>();
        listSort.add(new sort_item("Sở thích"));
        listSort.add(new sort_item("Thời gian"));
        listSort.add(new sort_item("Chi phí"));

        sortAdapter = new sort_Adapter(listSort, (v, item) -> showFilterPopup(v, item));
        rcvSelect.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        rcvSelect.setAdapter(sortAdapter);

        // --- KHỞI TẠO DANH SÁCH HÌNH ẢNH ---
        rcvHobby = view.findViewById(R.id.activity);
        mListHobbyFull = getListHobby(); // Load 12 mục offline có sẵn
        hobbyAdapter = new hobby_adapter(new ArrayList<>(mListHobbyFull));
        rcvHobby.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        rcvHobby.setAdapter(hobbyAdapter);

        // --- TẢI DỮ LIỆU ONLINE VÀ CẬP NHẬT SORT ---
        fetchDataFromSupabase();

        // --- XỬ LÝ TÌM KIẾM ---
        EditText edtSearch = view.findViewById(R.id.action_search);
        edtSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                performSearch(s.toString());
            }
            @Override public void afterTextChanged(Editable s) {}
        });
    }

    private void fetchDataFromSupabase() {
        SupabaseAPI api = Supabaseclient.getClient().create(SupabaseAPI.class);

        // 1. Lấy dữ liệu hiển thị (Hình ảnh, tên điểm)
        api.getDanhSachKhamPha().enqueue(new Callback<List<home_hobby_item>>() {
            @Override
            public void onResponse(Call<List<home_hobby_item>> call, Response<List<home_hobby_item>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    mListHobbyFull.addAll(response.body());
                    applyLocalFilters();
                }
            }
            @Override public void onFailure(Call<List<home_hobby_item>> call, Throwable t) {}
        });

        // 2. Lấy dữ liệu cho thanh SORT (Thời gian, Chi phí từ bảng 'tuyen')
        api.getDanhSachBoLoc().enqueue(new Callback<List<home_hobby_item>>() {
            @Override
            public void onResponse(Call<List<home_hobby_item>> call, Response<List<home_hobby_item>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    // Cập nhật 3 danh sách: listDataSothich, listDataThoigian, listDataChiphi
                    updateFilterLists(response.body());

                    // Quan trọng: Thông báo adapter để PopupMenu không bị báo "Đang tải"
                    sortAdapter.notifyDataSetChanged();
                    Log.d("SORT_DEBUG", "Đã nạp xong dữ liệu Sort từ bảng Tuyen");
                }
            }
            @Override public void onFailure(Call<List<home_hobby_item>> call, Throwable t) {
                Log.e("SORT_DEBUG", "Lỗi lấy bảng tuyen: " + t.getMessage());
            }
        });
    }

    private void updateFilterLists(List<home_hobby_item> data) {
        listDataSothich.clear(); listDataSothich.add("Tất cả");
        listDataThoigian.clear(); listDataThoigian.add("Tất cả");
        listDataChiphi.clear(); listDataChiphi.add("Tất cả");

        for (home_hobby_item item : data) {
            // Lấy tên tuyến/điểm cho mục Sở thích
            String st = item.getTen_diem();
            if (st != null && !listDataSothich.contains(st)) listDataSothich.add(st);

            // Lấy thời gian
            String tg = item.getdurationId();
            if (tg != null && !listDataThoigian.contains(tg)) listDataThoigian.add(tg);

            // Lấy chi phí
            String cp = item.getcostId();
            if (cp != null && !listDataChiphi.contains(cp)) listDataChiphi.add(cp);
        }
    }

    private void showFilterPopup(View view, sort_item currentSortItem) {
        ContextThemeWrapper wrapper = new ContextThemeWrapper(getContext(), R.style.CustomPopupMenuStyle);
        PopupMenu popup = new PopupMenu(wrapper, view);

        int position = listSort.indexOf(currentSortItem);
        List<String> currentData;

        // Chọn danh sách dữ liệu tương ứng với nút bấm
        if (position == 0) currentData = listDataSothich;
        else if (position == 1) currentData = listDataThoigian;
        else currentData = listDataChiphi;

        // Đổ dữ liệu vào Menu Popup
        if (currentData.isEmpty() || (currentData.size() == 1 && currentData.get(0).equals("Tất cả"))) {
            popup.getMenu().add("Đang tải dữ liệu...");
        } else {
            for (String s : currentData) {
                popup.getMenu().add(s);
            }
        }

        popup.setOnMenuItemClickListener(menuItem -> {
            String selectedValue = menuItem.getTitle().toString();
            if (selectedValue.equals("Đang tải dữ liệu...")) return false;

            currentSortItem.setTitle(selectedValue);
            sortAdapter.notifyItemChanged(position);

            if (position == 0) selectedSothich = selectedValue;
            else if (position == 1) selectedThoigian = selectedValue;
            else if (position == 2) selectedChiphi = selectedValue;

            applyLocalFilters();
            filterViewModel.setFilters(selectedSothich, selectedThoigian, selectedChiphi);

            return true;
        });
        popup.show();
    }

    private void applyLocalFilters() {
        List<home_hobby_item> filteredList = new ArrayList<>();
        for (home_hobby_item item : mListHobbyFull) {

            String name = (item.getTen_diem() != null) ? item.getTen_diem() : (item.getActId() != null ? item.getActId() : "");
            String duration = (item.getdurationId() != null) ? item.getdurationId() : "";
            String cost = (item.getcostId() != null) ? item.getcostId() : "";

            boolean matchSothich = (selectedSothich.isEmpty() || selectedSothich.equals("Tất cả") || selectedSothich.equals("Sở thích") || name.equalsIgnoreCase(selectedSothich));
            boolean matchThoigian = (selectedThoigian.isEmpty() || selectedThoigian.equals("Tất cả") || selectedThoigian.equals("Thời gian") || duration.equalsIgnoreCase(selectedThoigian));
            boolean matchChiphi = (selectedChiphi.isEmpty() || selectedChiphi.equals("Tất cả") || selectedChiphi.equals("Chi phí") || cost.equalsIgnoreCase(selectedChiphi));

            if (matchSothich && matchThoigian && matchChiphi) {
                filteredList.add(item);
            }
        }
        hobbyAdapter.updateList(filteredList);
    }

    private void performSearch(String text) {
        List<home_hobby_item> filteredList = new ArrayList<>();
        String query = removeAccent(text.toLowerCase().trim());
        for (home_hobby_item item : mListHobbyFull) {
            String nameToSearch = (item.getTen_diem() != null) ? item.getTen_diem() : item.getActId();
            if (nameToSearch == null) nameToSearch = "";
            String itemName = removeAccent(nameToSearch.toLowerCase());
            if (itemName.contains(query)) filteredList.add(item);
        }
        hobbyAdapter.updateList(filteredList);
    }

    public String removeAccent(String s) {
        if (s == null) return "";
        String temp = Normalizer.normalize(s, Normalizer.Form.NFD);
        Pattern pattern = Pattern.compile("\\p{InCombiningDiacriticalMarks}+");
        return pattern.matcher(temp).replaceAll("").replace('đ', 'd').replace('Đ', 'D');
    }

    private List<home_hobby_item> getListHobby() {
        List<home_hobby_item> list = new ArrayList<>();

        list.add(new home_hobby_item(R.drawable.act_luuly, "Thác lưu ly", "Bù Gia Mập", "Check-in", "1 ngày", "500.000 VNĐ"));
        list.add(new home_hobby_item(R.drawable.act_giengtroi, "Giếng trời", "Bù Gia Mập", "Trekking", "2 ngày 1 đêm", "2.000.000 VNĐ"));
        list.add(new home_hobby_item(R.drawable.act_dakmai, "Thác Đắk Mai", "Bù Gia Mập", "Tắm suối", "Trong ngày", "1.500.000 VNĐ"));
        list.add(new home_hobby_item(R.drawable.act_caycodon, "Check-in Cây đổ", "Bù Gia Mập", "Check-in", "1 ngày", "500.000 VNĐ"));
        list.add(new home_hobby_item(R.drawable.act_swim, "Tắm suối Đắk Ca", "Bù Gia Mập", "Tắm suối", "1 ngày", "500.000 VNĐ"));
        list.add(new home_hobby_item(R.drawable.act_treking, "Treking rừng già", "Bù Gia Mập", "Trekking", "2 ngày 1 đêm", "1.000.000 VNĐ"));
        list.add(new home_hobby_item(R.drawable.act_jeepline, "Jeepline", "Bù Gia Mập", "Check-in", "1 ngày", "500.000 VNĐ"));
        list.add(new home_hobby_item(R.drawable.act_camping, "Camping", "Bù Gia Mập", "Tắm suối", "Trong ngày", "1.000.000 VNĐ"));
        list.add(new home_hobby_item(R.drawable.act_danhdu, "Đánh đu", "Bù Gia Mập", "Trekking", "2 ngày 1 đêm", "1.000.000 VNĐ"));

        list.add(new home_hobby_item(R.drawable.act_swim, "Tắm suối", "Bù Gia Mập", "Check-in", "1 ngày", "1.000.000 VNĐ"));
        list.add(new home_hobby_item(R.drawable.dv_chimcong, "Nghiên cứu", "Bù Gia Mập", "Tắm suối", "Trong ngày", "700.000 VNĐ"));
        list.add(new home_hobby_item(R.drawable.dv_dieuhoa, "Xem thú", "Bù Gia Mập", "Trekking", "2 ngày 1 đêm", "800.000 VNĐ"));
        return list;
    }
}