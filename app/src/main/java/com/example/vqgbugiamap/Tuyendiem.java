package com.example.vqgbugiamap;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class Tuyendiem {

    @SerializedName("ten_tuyen")
    private String tenTuyen;

    @SerializedName("tuyen_id")
    private int tuyenId;

    // Supabase trả về danh sách điểm thông qua quan hệ bảng trung gian
    @SerializedName("diem_du_lich")
    private List<DiemDuLichModel> listDiem;

    // Constructor rỗng cho GSON
    public Tuyendiem() {}

    // Hàm lấy tên tuyến - Để khớp với Fragment, mình đặt tên là getTen()
    public String getTen() {
        return (tenTuyen != null) ? tenTuyen : "Tên tuyến trống";
    }

    public int getTuyenId() {
        return tuyenId;
    }

    public List<DiemDuLichModel> getListDiem() {
        return listDiem;
    }

    // Class đại diện cho hình ảnh từ bảng DiemDuLich
    public static class DiemDuLichModel {
        @SerializedName("hinh")
        private String hinh;

        public String getHinh() {
            return hinh;
        }
    }
}