package com.example.vqgbugiamap.suggest;

import java.util.List;

/**
 * Model đại diện cho 1 SECTION gợi ý (tiêu đề + danh sách ảnh)
 * Ví dụ: "Treking suối Đắk-Ka và Cây Cô đơn" + 5 ảnh minh họa
 */
public class suggest_head_item {
    private String suggestId;              // Tiêu đề section (ví dụ: "Treking suối Đắk-Ka...")
    List<suggest_alb_item> AlbList;        // Danh sách ảnh album trong section

    /**
     * Constructor - Khởi tạo 1 section gợi ý
     * @param suggestId Tiêu đề section
     * @param AlbList   Danh sách ảnh album
     */
    public suggest_head_item(String suggestId, List<suggest_alb_item> AlbList) {
        this.suggestId = suggestId;
        this.AlbList = AlbList;
    }

    /** Getter - Lấy tiêu đề section */
    String SuggestId() { return suggestId; }

    /** Getter - Lấy danh sách ảnh album */
    List<suggest_alb_item> AlbList() { return AlbList; }
}
