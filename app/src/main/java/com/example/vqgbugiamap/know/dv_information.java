package com.example.vqgbugiamap.know;

public class dv_information {
    // Đưa toàn bộ khai báo biến lên đầu Class
    private Object dv_view1;      // Đổi thành Object để nhận cả int (drawable) và String (URL)
    private String dv_group1;     // Nhóm quý hiếm
    private String dv_tvName;     // Tên Động vật
    private String tv_DV;         // Mô tả loài

    // 1. Constructor (Phải để dưới phần khai báo biến)
    public dv_information(Object dv_view1, String dv_group1, String dv_tvName, String tv_DV) {
        this.dv_view1 = dv_view1;
        this.dv_group1 = dv_group1;
        this.dv_tvName = dv_tvName;
        this.tv_DV = tv_DV;
    }

    // 2. Getter và Setter
    public Object getDv_view1() {
        return dv_view1;
    }

    public void setDv_view1(Object dv_view1) {
        this.dv_view1 = dv_view1;
    }

    public String getDv_group1() {
        return dv_group1;
    }

    public void setDv_group1(String dv_group1) {
        this.dv_group1 = dv_group1;
    }

    public String getTv_DV() {
        return tv_DV;
    }

    public void setTv_DV(String tv_DV) {
        this.tv_DV = tv_DV;
    }

    public String getDv_tvName() {
        return dv_tvName;
    }

    public void setDv_tvName(String dv_tvName) {
        this.dv_tvName = dv_tvName;
    }
}