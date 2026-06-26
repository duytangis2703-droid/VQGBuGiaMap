package com.example.vqgbugiamap.download; // Nhớ kiểm tra lại package name cho đúng với máy bạn nhé

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import com.example.vqgbugiamap.R;

import org.json.JSONArray;
import org.json.JSONObject;

public class ProfileFragment extends Fragment {

    // Khai báo hộp chứa danh sách tuyến đường
    private LinearLayout routesContainer;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.layout_bottom_sheet_user, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Ánh xạ các thành phần
//        TextView tvAccount = view.findViewById(R.id.tv_account);
        Button btnLogout = view.findViewById(R.id.btn_logout);
        routesContainer = view.findViewById(R.id.ll_downloaded_routes_container);

//        if (tvAccount != null) {
//            tvAccount.setOnClickListener(v -> {
//                Toast.makeText(getContext(), "Mở trang Thông tin tài khoản", Toast.LENGTH_SHORT).show();
//            });
//        }

        if (btnLogout != null) {
            btnLogout.setOnClickListener(v -> {
                Toast.makeText(getContext(), "Đã đăng xuất thành công!", Toast.LENGTH_SHORT).show();
            });
        }

        // Tự động load danh sách tuyến đường khi mở Tab
        loadDownloadedRoutes();
    }

    // Hàm đọc dữ liệu và in trực tiếp ra màn hình với thiết kế dạng Khung (Card)
    private void loadDownloadedRoutes() {
        if (routesContainer == null) return;

        SharedPreferences prefs = requireContext().getSharedPreferences("OfflineRoutes", Context.MODE_PRIVATE);
        String savedRoutesJson = prefs.getString("routes_list", "[]");

        try {
            JSONArray routesArray = new JSONArray(savedRoutesJson);

            // Xóa sạch các view cũ trước khi load lại
            routesContainer.removeAllViews();

            // Xử lý khi chưa tải tuyến đường nào
            if (routesArray.length() == 0) {
                TextView emptyView = new TextView(getContext());
                emptyView.setText("Chưa có tuyến đường nào được tải.");
                emptyView.setTextColor(Color.GRAY);
                emptyView.setPadding(0, 16, 0, 16);
                routesContainer.addView(emptyView);
                return;
            }

            // Lấy hiệu ứng chớp (Ripple) khi bấm
            TypedValue outValue = new TypedValue();
            requireContext().getTheme().resolveAttribute(android.R.attr.selectableItemBackground, outValue, true);

            for (int i = 0; i < routesArray.length(); i++) {
                JSONObject obj = routesArray.getJSONObject(i);
                String title = obj.getString("title"); // Tiêu đề đang lưu
                String pointsJsonStr = obj.getJSONArray("points").toString();

                // 1. TẠO KHUNG BÊN NGOÀI (Container cho mỗi item)
                LinearLayout cardView = new LinearLayout(getContext());
                LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );
                cardParams.setMargins(0, 0, 0, 32); // Khoảng cách giữa các khung là 32dp
                cardView.setLayoutParams(cardParams);
                cardView.setOrientation(LinearLayout.VERTICAL);
                cardView.setPadding(40, 40, 40, 40); // Căn lề chữ bên trong khung

                // 2. VẼ VIỀN VÀ BO GÓC CHO KHUNG
                GradientDrawable border = new GradientDrawable();
                border.setColor(Color.WHITE); // Màu nền của khung
                border.setStroke(3, Color.parseColor("#E0E0E0")); // Độ dày và màu của viền
                border.setCornerRadius(24f); // Độ bo tròn của góc (24f)
                cardView.setBackground(border);

                // Thêm hiệu ứng bấm vào khung
                cardView.setClickable(true);
                cardView.setForeground(ContextCompat.getDrawable(requireContext(), outValue.resourceId));

                // 3. TẠO DÒNG CHỮ TRONG KHUNG
                TextView titleView = new TextView(getContext());
                titleView.setText(title);
                titleView.setTextSize(16f);
                titleView.setTextColor(Color.BLACK);
                titleView.setTypeface(null, Typeface.BOLD); // In đậm

                // Nhét chữ vào trong khung
                cardView.addView(titleView);

                // 4. BẮT SỰ KIỆN KHI BẤM VÀO KHUNG
                cardView.setOnClickListener(v -> {
                    Bundle bundle = new Bundle();
                    bundle.putString("OFFLINE_TITLE", title);
                    bundle.putString("OFFLINE_POINTS", pointsJsonStr);

                    // Gửi dữ liệu qua Fragment Bản đồ
                    getParentFragmentManager().setFragmentResult("REQUEST_OFFLINE_ROUTE", bundle);

                    Toast.makeText(getContext(), "Đã load: " + title + "\nQuay lại Tab Bản đồ để xem nhé!", Toast.LENGTH_LONG).show();
                });

                // 5. NHÉT KHUNG VÀO DANH SÁCH CHÍNH
                routesContainer.addView(cardView);
            }

        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getContext(), "Lỗi khi đọc danh sách!", Toast.LENGTH_SHORT).show();
        }
    }
}