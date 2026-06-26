package com.example.vqgbugiamap.home;

import com.google.gson.annotations.SerializedName;

public class home_hobby_item {

    // --- 1. DỮ LIỆU TỪ SUPABASE (Cột thật trong DB) ---
    @SerializedName("diemdulich_id")
    private int diemdulich_id;

    @SerializedName("ten_diem")
    private String ten_diem;

    @SerializedName("hinh")
    private String hinh;

    @SerializedName("tuyen_id")
    private long tuyen_id; // Đổi sang long để tránh lỗi kiểu dữ liệu int8 từ DB

    @SerializedName("ten_tuyen")
    private String ten_tuyen;

    @SerializedName("hinh_dai_dien")
    private String hinh_dai_dien;

    @SerializedName("so_thich")
    private String categoryId;

    @SerializedName("thoi_gian")
    private String durationId;

    @SerializedName("giaca")
    private String costId;

    // --- 2. CÁC BIẾN PHỤ TRỢ ---
    private int resourced;
    private String actId;
    private String locationId;

    // --- 3. CONSTRUCTORS ---

    // Constructor rỗng bắt buộc cho GSON/Retrofit
    public home_hobby_item() {
    }

    // Constructor đầy đủ tham số
    public home_hobby_item(int resourced, String actId, String locationId,
                           String categoryId, String durationId, String costId) {
        this.resourced = resourced;
        this.actId = actId;
        this.locationId = locationId;
        this.categoryId = categoryId;
        this.durationId = durationId;
        this.costId = costId;
    }

    // --- 4. CÁC PHƯƠNG THỨC GETTER (Dùng để lấy dữ liệu) ---

    // Lấy tên tuyến (Dùng để nạp vào suggest_head_item)
    public String getTen_tuyen() {
        if (ten_tuyen != null && !ten_tuyen.isEmpty()) {
            return ten_tuyen;
        }
        return (actId != null) ? actId : "";
    }

    // Lấy ID tuyến (Ép kiểu về int để dùng trong switch-case lấy ảnh)
    public int getTuyen_id() {
        return (int) tuyen_id;
    }

    public String getTen_diem() {
        if (ten_diem != null) return ten_diem;
        return getTen_tuyen();
    }

    public String getHinh_online() {
        if (hinh != null && !hinh.isEmpty()) return hinh;
        return (hinh_dai_dien != null) ? hinh_dai_dien : "";
    }

    public String getLocationId() { return (locationId != null) ? locationId : ""; }
    public String getActId() { return (actId != null) ? actId : ""; }
    public int getResourced() { return resourced; }
    public String getcategoryId() { return categoryId; }
    public String getdurationId() { return durationId; }
    public String getcostId() { return costId; }
    public int getDiemdulich_id() { return diemdulich_id; }

    // --- 5. CÁC PHƯƠNG THỨC SETTER (Để đảm bảo tính linh hoạt) ---
    public void setTen_tuyen(String ten_tuyen) { this.ten_tuyen = ten_tuyen; }
    public void setTuyen_id(long tuyen_id) { this.tuyen_id = tuyen_id; }
}