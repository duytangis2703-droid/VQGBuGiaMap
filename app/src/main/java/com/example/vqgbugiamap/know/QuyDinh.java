package com.example.vqgbugiamap.know;

import com.google.gson.annotations.SerializedName;

public class QuyDinh {

    @SerializedName("idqd") // Tên cột trong Supabase (nếu có)
    private int id;

    @SerializedName("doituongbitacdong") // Phải trùng khớp 100% với tên cột
    private String doiTuongTacDong;

    @SerializedName("hanhvi")
    private String hanhVi;

    @SerializedName("hinhphat")
    private String hinhPhat;

    // --- Constructor rỗng cần thiết cho GSON ---
    public QuyDinh() {
    }

    public QuyDinh(String doiTuongTacDong, String hanhVi, String hinhPhat) {
        this.doiTuongTacDong = doiTuongTacDong;
        this.hanhVi = hanhVi;
        this.hinhPhat = hinhPhat;
    }

    // --- Getter & Setter ---
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getDoiTuongTacDong() { return doiTuongTacDong; }
    public void setDoiTuongTacDong(String doiTuongTacDong) { this.doiTuongTacDong = doiTuongTacDong; }

    public String getHanhVi() { return hanhVi; }
    public void setHanhVi(String hanhVi) { this.hanhVi = hanhVi; }

    public String getHinhPhat() { return hinhPhat; }
    public void setHinhPhat(String hinhPhat) { this.hinhPhat = hinhPhat; }
}