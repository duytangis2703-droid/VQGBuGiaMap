package com.example.vqgbugiamap.Connection;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.vqgbugiamap.suggest.suggest_head_item;

public class SharedRouteViewModel extends ViewModel {

    // Khởi tạo MutableLiveData để chứa dữ liệu của tuyến đường được chọn
    private final MutableLiveData<suggest_head_item> selectedRoute = new MutableLiveData<>();

    // Hàm nhận dữ liệu: Gọi ở Fragment Gợi ý (khi click vào item trong RecyclerView)
    public void setSelectedRoute(suggest_head_item item) {
        selectedRoute.setValue(item);
    }

    // Hàm lấy dữ liệu: Gọi ở Fragment Kiến thức để observe (lắng nghe) và vẽ bản đồ
    public LiveData<suggest_head_item> getSelectedRoute() {
        return selectedRoute;
    }
}