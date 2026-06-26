package com.example.vqgbugiamap.home;

/**
 * Model đại diện cho 1 tiêu chí lọc trên trang Khám Phá
 * Ví dụ: "Sở thích", "Chi phí", "Thời gian"
 */
public class sort_item {
    private String title; // Đổi từ name thành title cho đồng bộ với logic Fragment

    /**
     * Constructor - Khởi tạo tiêu chí lọc
     * @param title Tên tiêu chí (ví dụ: "Sở thích")
     */
    public sort_item(String title) {
        this.title = title;
    }

    /** * Getter - Lấy tên tiêu chí
     * Hàm này phải là getTitle() để khớp với lệnh gọi trong Fragment
     */
    public String getTitle() {
        return title;
    }

    /** Setter - Cập nhật tên tiêu chí (nếu cần) */
    public void setTitle(String title) {
        this.title = title;
    }
}