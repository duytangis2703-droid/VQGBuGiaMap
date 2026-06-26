package com.example.vqgbugiamap.data;

import com.google.gson.annotations.SerializedName;
import com.google.gson.JsonObject;

public class Tuyen {
    @SerializedName("tuyen_id")
    private int tuyenId;

    @SerializedName("ten")
    private String ten;

    @SerializedName("thoi_gian")
    private String thoiGian;

    @SerializedName("giaca")
    private double giaCa;

    @SerializedName("geometry_geojson")
    private JsonObject geom;

    // --- Các hàm Getters để lấy dữ liệu ra ---
    public int getTuyenId() { return tuyenId; }
    public String getTen() { return ten; }
    public String getThoiGian() { return thoiGian; }
    public double getGiaCa() { return giaCa; }
    public JsonObject getGeom() { return geom; }
}
