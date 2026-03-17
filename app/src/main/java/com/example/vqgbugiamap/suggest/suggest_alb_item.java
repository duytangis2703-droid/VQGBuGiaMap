package com.example.vqgbugiamap.suggest;

/**
 * Model đại diện cho 1 ảnh trong album gợi ý
 * Lưu trữ ID drawable của ảnh (ví dụ: R.drawable.act_swim)
 */
public class suggest_alb_item {
    private int albID;  // ID ảnh drawable

    /** Getter - Lấy ID ảnh */
    public int getAlbID() { return albID; }

    /** Setter - Gán ID ảnh */
    public void setAlbID(int albID) { this.albID = albID; }

    /**
     * Constructor - Khởi tạo 1 ảnh album
     * @param albID ID drawable của ảnh (ví dụ: R.drawable.act_swim)
     */
    public suggest_alb_item(int albID) {
        this.albID = albID;
    }
}
