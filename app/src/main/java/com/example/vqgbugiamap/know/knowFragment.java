package com.example.vqgbugiamap.know;

import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.vqgbugiamap.R;

import java.util.ArrayList;

/**
 * Fragment trang Kiến Thức - Hiển thị danh sách các loài động vật
 * Dữ liệu được chia thành các nhóm (ví dụ: Nhóm nguy cấp 1, 2, 3)
 * Mỗi nhóm chứa danh sách các loài với thông tin chi tiết
 */
public class knowFragment extends Fragment {

    // RecyclerView chính - chứa danh sách các nhóm động vật
    RecyclerView DvRecycleView;

    // Danh sách các nhóm động vật (mỗi nhóm chứa nhiều loài)
    ArrayList<dv_group> DvGroup;

    // Danh sách loài trong từng nhóm nguy cấp
    ArrayList<dv_information> Dv_Nhom_1;  // Nhóm 1: Cực kỳ nguy cấp
    ArrayList<dv_information> Dv_Nhom_2;  // Nhóm 2: Nguy cấp
    ArrayList<dv_information> Dv_Nhom_3;  // Nhóm 3: Sắp nguy cấp

    @Override
    public View onCreateView(@Nullable LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        // Inflate layout trang kiến thức
        View DvView = inflater.inflate(R.layout.know_fragment, container, false);

        // Tìm RecyclerView trong layout
        DvRecycleView = DvView.findViewById(R.id.dv_item);

        // Khởi tạo các danh sách rỗng
        Dv_Nhom_1 = new ArrayList<>();
        Dv_Nhom_2 = new ArrayList<>();
        Dv_Nhom_3 = new ArrayList<>();
        DvGroup = new ArrayList<>();

        // ===== NHÓM 1: Động vật Nguy cấp cực kỳ =====

        // Culi Nhỏ - Linh trưởng nhỏ sống về đêm
        Dv_Nhom_1.add(new dv_information(R.drawable.dv_culinho,
                "Tên:", "Culi Nhỏ",
                "Đặc điểm:", "Mắt to tròn, lông mềm nâu vàng",
                "Thức ăn:", "Côn trùng, trái cây, nhựa cây",
                "Vai trò:", "Phát tán hạt giống, kiểm soát côn trùng",
                "Sinh sản:", "Đẻ 1-2 con/lứa, mang thai 6 tháng"));

        // Voọc Chà Vá Chân Đen - Linh trưởng đặc hữu quý hiếm
        Dv_Nhom_1.add(new dv_information(R.drawable.dv_voocchava,
                "Tên:", "Voọc Chà Vá Chân Đen",
                "Đặc điểm:", "Lông nhiều màu sắc, chân đen đặc trưng",
                "Thức ăn:", "Lá cây, chồi non, trái cây",
                "Vai trò:", "Chỉ thị sức khỏe rừng nguyên sinh",
                "Sinh sản:", "Đẻ 1 con/lứa, mang thai 6-7 tháng"));

        // Vượn Đen Má Vàng - Linh trưởng hót hay
        Dv_Nhom_1.add(new dv_information(R.drawable.dv_vuondenmavang,
                "Tên:", "Vượn Đen Má Vàng",
                "Đặc điểm:", "Lông đen, má vàng, tay dài",
                "Thức ăn:", "Trái cây, lá non, côn trùng",
                "Vai trò:", "Phát tán hạt giống tầm xa",
                "Sinh sản:", "Đẻ 1 con/lứa, nuôi con 2 năm"));

        // Thêm nhóm 1 vào danh sách
        DvGroup.add(new dv_group("Động vật Nguy cấp nhóm 1", Dv_Nhom_1));

        // ===== NHÓM 2: Động vật Nguy cấp =====

        // Chim Công - Biểu tượng của VQG Bù Gia Mập
        Dv_Nhom_2.add(new dv_information(R.drawable.dv_chimcong,
                "Tên:", "Chim Công",
                "Đặc điểm:", "Đuôi dài xòe hình quạt, lông xanh lục",
                "Thức ăn:", "Hạt, côn trùng, thằn lằn nhỏ",
                "Vai trò:", "Kiểm soát quần thể côn trùng",
                "Sinh sản:", "Đẻ 4-8 trứng, ấp 28 ngày"));

        // Khỉ Đuôi Lợn - Linh trưởng phổ biến
        Dv_Nhom_2.add(new dv_information(R.drawable.dv_khiduoilon,
                "Tên:", "Khỉ Đuôi Lợn",
                "Đặc điểm:", "Đuôi ngắn cong, lông nâu xám",
                "Thức ăn:", "Trái cây, côn trùng, lá non",
                "Vai trò:", "Phát tán hạt giống trong rừng",
                "Sinh sản:", "Đẻ 1 con/lứa, mang thai 6 tháng"));

        // Khỉ Mặt Đỏ
        Dv_Nhom_2.add(new dv_information(R.drawable.dv_khimatdo,
                "Tên:", "Khỉ Mặt Đỏ",
                "Đặc điểm:", "Mặt đỏ, lông nâu đỏ",
                "Thức ăn:", "Trái cây, lá, hạt",
                "Vai trò:", "Duy trì đa dạng thực vật",
                "Sinh sản:", "Đẻ 1 con/lứa"));

        // Thêm nhóm 2 vào danh sách
        DvGroup.add(new dv_group("Động vật Nguy cấp nhóm 2", Dv_Nhom_2));

        // ===== NHÓM 3: Động vật Sắp nguy cấp =====

        // Hồng Hoàng - Chim lớn biểu tượng rừng nhiệt đới
        Dv_Nhom_3.add(new dv_information(R.drawable.dv_honghoang,
                "Tên:", "Hồng Hoàng",
                "Đặc điểm:", "Mỏ to có sừng, lông đen trắng",
                "Thức ăn:", "Trái cây, côn trùng, động vật nhỏ",
                "Vai trò:", "Phát tán hạt cây gỗ lớn",
                "Sinh sản:", "Đẻ 2-3 trứng, ấp trong hốc cây"));

        // Tê Tê - Động vật có vảy duy nhất
        Dv_Nhom_3.add(new dv_information(R.drawable.dv_tete,
                "Tên:", "Tê Tê Java",
                "Đặc điểm:", "Toàn thân phủ vảy cứng, cuộn tròn khi gặp nguy",
                "Thức ăn:", "Kiến, mối",
                "Vai trò:", "Kiểm soát quần thể mối, kiến",
                "Sinh sản:", "Đẻ 1 con/lứa, con bám lưng mẹ"));

        // Mèo Rừng
        Dv_Nhom_3.add(new dv_information(R.drawable.dv_meorung,
                "Tên:", "Mèo Rừng",
                "Đặc điểm:", "Lông vàng đốm đen, tai tròn",
                "Thức ăn:", "Chuột, chim, thằn lằn",
                "Vai trò:", "Kiểm soát quần thể gặm nhấm",
                "Sinh sản:", "Đẻ 2-4 con/lứa"));

        // Diều Hoa - Chim săn mồi
        Dv_Nhom_3.add(new dv_information(R.drawable.dv_dieuhoa,
                "Tên:", "Diều Hoa Miến Điện",
                "Đặc điểm:", "Cánh rộng, lông nâu đốm trắng",
                "Thức ăn:", "Chuột, rắn, động vật nhỏ",
                "Vai trò:", "Động vật săn mồi đỉnh chuỗi thức ăn",
                "Sinh sản:", "Đẻ 1-2 trứng, làm tổ trên cây cao"));

        // Thêm nhóm 3 vào danh sách
        DvGroup.add(new dv_group("Động vật Nguy cấp nhóm 3", Dv_Nhom_3));

        // === Thiết lập RecyclerView ===
        if (DvRecycleView != null) {
            // LayoutManager dọc cho danh sách nhóm
            DvRecycleView.setLayoutManager(new LinearLayoutManager(getContext()));

            // Gán Adapter để hiển thị danh sách nhóm ĐV
            dv_Group_Adapter dv_Group_Adapter = new dv_Group_Adapter(DvGroup, getContext());
            DvRecycleView.setAdapter(dv_Group_Adapter);
        }

        return DvView;
    }
}