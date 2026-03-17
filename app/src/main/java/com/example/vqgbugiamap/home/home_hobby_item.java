package com.example.vqgbugiamap.home;

/**
 * Model đại diện cho 1 hoạt động (Hobby) trên trang Khám Phá
 * Lưu trữ: ảnh minh họa, tên hoạt động, và địa điểm
 */
public class home_hobby_item {

    private int resourced;       // ID ảnh drawable (ví dụ: R.drawable.act_swim)
    private String actId;        // Tên hoạt động (ví dụ: "Tắm suối")
    private String locationId;   // Địa điểm (ví dụ: "VQG Bù Gia Mập")

    // === Getter & Setter ===

    public int getResourced() { return resourced; }
    public void setResourced(int resourced) { this.resourced = resourced; }

    public String getActId() { return actId; }
    public void setActId(String actId) { this.actId = actId; }

    public String getLocationId() { return locationId; }
    public void setLocationId(String locationId) { this.locationId = locationId; }

    /**
     * Constructor - Khởi tạo 1 hoạt động
     * @param resourced   ID ảnh drawable minh họa
     * @param actId       Tên hoạt động
     * @param locationId  Địa điểm diễn ra
     */
    public home_hobby_item(int resourced, String actId, String locationId) {
        this.resourced = resourced;
        this.actId = actId;
        this.locationId = locationId;
    }
}
