package com.example.vqgbugiamap.know; // Kiểm tra kỹ package của bạn

import com.google.gson.annotations.SerializedName;

public class Sinhvat {
    @SerializedName("id_sv")
    private int id_sv;

    @SerializedName("tenloai")
    private String tenloai;

    @SerializedName("dacdiem")
    private String dacdiem;

    @SerializedName("loai")
    private String loai; // Dữ liệu sẽ là "Động vật" hoặc "Thực vật"

    @SerializedName("capdoquyhiem")
    private String capdoquyhiem;

    @SerializedName("hinh1")
    private String hinh1;

    public int getId_sv() {
        return id_sv;
    }

    public void setId_sv(int id_sv) {
        this.id_sv = id_sv;
    }

    public String getTenloai() {
        return tenloai;
    }

    public void setTenloai(String tenloai) {
        this.tenloai = tenloai;
    }

    public String getDacdiem() {
        return dacdiem;
    }

    public void setDacdiem(String dacdiem) {
        this.dacdiem = dacdiem;
    }

    public String getLoai() {
        return loai;
    }

    public void setLoai(String loai) {
        this.loai = loai;
    }

    public String getCapdoquyhiem() {
        return capdoquyhiem;
    }

    public void setCapdoquyhiem(String capdoquyhiem) {
        this.capdoquyhiem = capdoquyhiem;
    }

    public String getHinh1() {
        return hinh1;
    }

    public void setHinh1(String hinh1) {
        this.hinh1 = hinh1;
    }

    public Sinhvat(int id_sv, String tenloai, String dacdiem, String loai, String capdoquyhiem, String hinh1) {
        this.id_sv = id_sv;
        this.tenloai = tenloai;
        this.dacdiem = dacdiem;
        this.loai = loai;
        this.capdoquyhiem = capdoquyhiem;
        this.hinh1 = hinh1;
    }
}


