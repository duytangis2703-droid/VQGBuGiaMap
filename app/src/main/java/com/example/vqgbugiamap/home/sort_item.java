package com.example.vqgbugiamap.home;

/**
 * Model đại diện cho 1 tiêu chí lọc trên trang Khám Phá
 * Ví dụ: "Sở thích", "Chi phí", "Thời gian"
 */
public class sort_item {
    private String name;  // Tên tiêu chí lọc

    /**
     * Constructor - Khởi tạo tiêu chí lọc
     * @param name Tên tiêu chí (ví dụ: "Sở thích")
     */
    public sort_item(String name) {
        this.name = name;
    }

    /** Getter - Lấy tên tiêu chí */
    public String getName() {
        return name;
    }
}