package com.example.vqgbugiamap.Connection;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.vqgbugiamap.suggest.suggest_head_item;

public class FilterViewModel extends ViewModel {
    // 1. Lưu trữ mảng String gồm: [Sở thích, Thời gian, Chi phí] để lọc danh sách
    public final MutableLiveData<String[]> filterData = new MutableLiveData<>();

    // 2. Lưu trữ item gợi ý được chọn để hiển thị lên bản đồ
    private final MutableLiveData<suggest_head_item> selectedRoute = new MutableLiveData<>();

    // Hàm cập nhật bộ lọc
    public void setFilters(String sothich, String thoigian, String chiphi) {
        filterData.setValue(new String[]{sothich, thoigian, chiphi});
    }

    // Hàm reset bộ lọc về mặc định
    public void resetFilters() {
        filterData.setValue(new String[]{"", "", ""});
    }

    // --- CÁC HÀM MỚI ĐỂ XỬ LÝ CHUYỂN TAB DỮ LIỆU ---

    /**
     * Khi nhấn vào 1 gợi ý ở danh sách, gọi hàm này để lưu dữ liệu lại
     */
    public void setSelectedRoute(suggest_head_item item) {
        selectedRoute.setValue(item);
    }

    /**
     * Ở Fragment Bản đồ, gọi hàm này để quan sát (observe) tuyến đường nào vừa được nhấn
     */
    public LiveData<suggest_head_item> getSelectedRoute() {
        return selectedRoute;
    }
}