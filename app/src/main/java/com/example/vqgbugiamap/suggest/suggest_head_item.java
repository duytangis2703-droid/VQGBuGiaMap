package com.example.vqgbugiamap.suggest;

import java.util.ArrayList;
import java.util.List;

public class suggest_head_item {
    private String suggestId;              // Tên tuyến đường
    private List<suggest_alb_item> albList; // Danh sách ảnh album

    // 1. Constructor không tham số (Dùng cho Firebase/Gson nếu cần)
    public suggest_head_item() {
        this.albList = new ArrayList<>();
    }

    // 2. Constructor có tham số (Dùng để nạp dữ liệu từ DB vào Fragment)
    public suggest_head_item(String suggestId, List<suggest_alb_item> albList) {
        this.suggestId = suggestId;
        this.albList = albList;
    }

    /**
     * PHƯƠNG THỨC QUAN TRỌNG: Trả về tên tuyến để hiển thị lên khung xanh.
     * Tên hàm phải khớp 100% với item.SuggestId() trong Fragment/Adapter.
     */
    public String SuggestId() {
        return (suggestId != null) ? suggestId : "";
    }

    /**
     * PHƯƠNG THỨC LẤY ALBUM: Trả về danh sách ảnh.
     * Khớp với item.AlbList() trong Adapter.
     */
    public List<suggest_alb_item> AlbList() {
        return albList;
    }

    // --- Các Getter/Setter bổ sung nếu cần ---
    public void setSuggestId(String suggestId) {
        this.suggestId = suggestId;
    }

    public void setAlbList(List<suggest_alb_item> albList) {
        this.albList = albList;
    }
}