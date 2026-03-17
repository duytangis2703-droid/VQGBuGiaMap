package com.example.vqgbugiamap;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/**
 * Fragment trang Học Hỏi - Hiển thị thông tin học hỏi về VQG
 * Hiện tại trang này đang ở trạng thái cơ bản (placeholder)
 * TODO: Bổ sung nội dung học hỏi về hệ sinh thái, bảo tồn, lịch sử VQG
 */
public class learningFragment extends Fragment {

    // Tham số truyền vào Fragment (hiện chưa sử dụng)
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    private String mParam1;
    private String mParam2;

    // Constructor rỗng bắt buộc cho Fragment
    public learningFragment() {
    }

    /**
     * Factory method - Tạo instance mới của Fragment với tham số
     * @param param1 Tham số 1 (chưa sử dụng)
     * @param param2 Tham số 2 (chưa sử dụng)
     * @return Instance mới của learningFragment
     */
    public static learningFragment newInstance(String param1, String param2) {
        learningFragment fragment = new learningFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Lấy tham số từ Bundle nếu có
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate layout trang học hỏi
        return inflater.inflate(R.layout.learning, container, false);
    }
}