package com.example.vqgbugiamap.data;

import com.example.vqgbugiamap.Tuyendiem;
import com.example.vqgbugiamap.home.home_hobby_item;
import com.example.vqgbugiamap.know.QuyDinh;
import com.example.vqgbugiamap.know.Sinhvat;
import com.google.gson.JsonObject;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface SupabaseAPI {

    @GET("rest/v1/tab1_khampha?select=*")
    Call<List<home_hobby_item>> getDanhSachKhamPha();

    @GET("rest/v1/tuyen?select=*")
    Call<List<home_hobby_item>> getDanhSachBoLoc();

    @GET("rest/v1/tuyen_bando?select=*")
    Call<List<Tuyen>> getDanhSachTuyenBanDo();

    @GET("rest/v1/tuyen?select=*")
    Call<List<Tuyen>> getDanhSachTuyen();

    @GET("rest/v1/tuyen?select=ten_tuyen,tuyen_id,diem_du_lich(hinh)")
    Call<List<Tuyendiem>> getSuggestData();

    @GET("rest/v1/sinh_vat")
    Call<List<Sinhvat>> getSinhVatByType(
            @Query("loai") String filter,
            @Query("select") String columns
    );

    // --- CHỈ THÊM ĐÚNG DÒNG NÀY ---
    @GET("rest/v1/quy_dinh")
    Call<List<QuyDinh>> getQuyDinh(
            @Query("select") String columns
    );
    // ------------------------------

    @POST("rest/v1/bang_diem")
    Call<Void> insertDanhGia(@Body JsonObject data);
}