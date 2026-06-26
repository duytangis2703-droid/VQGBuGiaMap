package com.example.vqgbugiamap;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProvider;

import com.example.vqgbugiamap.download.ProfileFragment;
import com.example.vqgbugiamap.learning.learningFragment;
import com.example.vqgbugiamap.databinding.ActivityMainBinding;
import com.example.vqgbugiamap.home.homeFragment;
import com.example.vqgbugiamap.know.knowFragment;
import com.example.vqgbugiamap.suggest.suggestFragment;
import com.example.vqgbugiamap.Connection.FilterViewModel;

/**
 * Activity chính của ứng dụng VQG Bù Gia Mập
 * Quản lý thanh điều hướng dưới (Bottom Navigation) và chuyển đổi giữa các Fragment
 * Cấu trúc: Header (cố định) + Frame Layout (chứa Fragment) + Bottom Navigation
 */
public class MainActivity extends AppCompatActivity {

    // ViewBinding - truy cập các view trong activity_main.xml mà không cần findViewById
    ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Khởi tạo ViewBinding và gán layout cho Activity
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Mặc định hiển thị trang Khám Phá (homeFragment) khi mở app
        replaceFragment(new homeFragment());

        // Lắng nghe sự kiện khi người dùng bấm vào các tab trong Bottom Navigation
        // 1. Hàm chuyển Tab (Giữ nguyên logic của bạn nhưng tối ưu lại switch-case cho gọn)
        binding.bottomNavigationView.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.explore) {
                replaceFragment(new homeFragment());
            } else if (id == R.id.home) {
                replaceFragment(new suggestFragment());
            } else if (id == R.id.know) {
                replaceFragment(new knowFragment());
            } else if (id == R.id.learning) {
                replaceFragment(new learningFragment());
            } else if (id == R.id.download) {
            replaceFragment(new ProfileFragment());
            }
            return true;
        });

// 2. THÊM MỚI: Tín hiệu Reset khi nhấn 2 lần liên tục (Reselect)
        binding.bottomNavigationView.setOnItemReselectedListener(item -> {
            int id = item.getItemId();

            // Chỉ Reset khi người dùng đang ở tab Khám phá hoặc Gợi ý
            if (id == R.id.explore || id == R.id.home) {

                // Kết nối tới ViewModel dùng chung
                FilterViewModel filterViewModel = new ViewModelProvider(this).get(FilterViewModel.class);

                // Bắn tín hiệu Reset: Gửi 3 chuỗi rỗng
                filterViewModel.setFilters("", "", "");

                // Thông báo cho người dùng
                Toast.makeText(this, "Đã khôi phục danh sách ban đầu", Toast.LENGTH_SHORT).show();
            }
        });
    }

    /**
     * Thay thế Fragment hiện tại bằng Fragment mới trong FrameLayout
     * @param fragment Fragment cần hiển thị (homeFragment, suggestFragment, knowFragment,...)
     */
    private void replaceFragment(Fragment fragment){
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
        // Thay thế nội dung trong frame_layout bằng fragment mới
        fragmentTransaction.replace(R.id.frame_layout, fragment);
        fragmentTransaction.commit();
    }
}
