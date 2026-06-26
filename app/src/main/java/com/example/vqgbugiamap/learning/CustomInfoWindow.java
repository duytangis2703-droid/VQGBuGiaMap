package com.example.vqgbugiamap.learning;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import com.example.vqgbugiamap.R;

import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.infowindow.MarkerInfoWindow;

public class CustomInfoWindow extends MarkerInfoWindow {

    private final String review;
    private final Bitmap photo;
    private final float rating;

    // Nhận dữ liệu truyền vào từ Fragment
    public CustomInfoWindow(int layoutResId, MapView mapView, String review, Bitmap photo, float rating) {
        super(layoutResId, mapView);
        this.review = review;
        this.photo = photo;
        this.rating = rating;
    }

    @Override
    public void onOpen(Object item) {
        // Ánh xạ các View từ layout_custom_infowindow.xml
        TextView tvReview = mView.findViewById(R.id.tv_info_review);
        RatingBar rbRating = mView.findViewById(R.id.rb_rating);
        ImageView ivPhoto = mView.findViewById(R.id.iv_info_photo);
        TextView tvName = mView.findViewById(R.id.tv_user_name);

        // Đổ dữ liệu người dùng đã lưu vào các View
        if (tvName != null) {
            tvName.setText("Khách tham quan");
        }

        if (tvReview != null) {
            tvReview.setText(review != null ? review : "");
        }

        if (rbRating != null) {
            rbRating.setRating(rating);
        }

        // Xử lý ẩn/hiện ảnh
        if (ivPhoto != null) {
            if (photo != null) {
                ivPhoto.setImageBitmap(photo);
                ivPhoto.setVisibility(View.VISIBLE);
            } else {
                ivPhoto.setVisibility(View.GONE);
            }
        }

        // Nhấn vào thân bong bóng để đóng lại
        if (mView != null) {
            mView.setOnClickListener(v -> close());
        }
    }

    @Override
    public void onClose() {
        // Có thể để trống
    }
}
