package com.example.vqgbugiamap.know;

public class thucVat_information {
    private Object thucvat_view;
    private String view_Thucvat_group;
    private String thucVat_name;
    private String tv_ThucVat;

    // Constructor
    public thucVat_information(Object thucvat_view, String view_Thucvat_group, String thucVat_name, String tv_ThucVat) {
        this.thucvat_view = thucvat_view;
        this.view_Thucvat_group = view_Thucvat_group;
        this.thucVat_name = thucVat_name;
        this.tv_ThucVat = tv_ThucVat;
    }

    // Getters and Setters
    public Object getThucvat_view() {
        return thucvat_view;
    }

    public void setThucvat_view(int thucvat_view) {
        this.thucvat_view = thucvat_view;
    }

    public String getView_Thucvat_group() {
        return view_Thucvat_group;
    }

    public void setView_Thucvat_group(String view_Thucvat_group) {
        this.view_Thucvat_group = view_Thucvat_group;
    }

    public String getThucVat_name() {
        return thucVat_name;
    }

    public void setThucVat_name(String thucVat_name) {
        this.thucVat_name = thucVat_name;
    }

    public String getTv_ThucVat() {
        return tv_ThucVat;
    }

    public void setTv_ThucVat(String tv_ThucVat) {
        this.tv_ThucVat = tv_ThucVat;
    }
}