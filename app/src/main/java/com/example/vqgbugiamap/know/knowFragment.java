package com.example.vqgbugiamap.know;

import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.vqgbugiamap.R;
import com.example.vqgbugiamap.data.Supabaseclient;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class knowFragment extends Fragment {

    private Button btnDv, btnTv, btnQd;
    private RecyclerView dvRecycleView, tvRecycleView;

    // --- BIẾN QUY ĐỊNH ---
    private View layoutQuyDinhContainer;  // Root của layout quy định
    private View layoutChiTietContainer;  // Container chứa bảng chi tiết trắng
    private Spinner spinnerDoiTuong;
    private TextView tvDetailTitle, tvHanhVi, tvHinhPhat;
    private RecyclerView rcvDoiTuong;     // RecyclerView phụ trong layout quy định
    private List<QuyDinh> allQuyDinhData = new ArrayList<>();

    // --- BIẾN SINH VẬT ---
    private ArrayList<dv_group> dvGroupList;
    private ArrayList<thucvat_group> tvGroupList;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.know_fragment, container, false);

        // 1. Ánh xạ View chính
        btnDv = view.findViewById(R.id.but_dv);
        btnTv = view.findViewById(R.id.but_tv);
        btnQd = view.findViewById(R.id.but_qd);
        dvRecycleView = view.findViewById(R.id.dv_item);
        tvRecycleView = view.findViewById(R.id.thucvat_item);

        // 2. Ánh xạ phần Quy Định (Tránh lỗi cannot find symbol)
        layoutQuyDinhContainer = view.findViewById(R.id.layout_quydinh_root);

        if (layoutQuyDinhContainer != null) {
            spinnerDoiTuong = layoutQuyDinhContainer.findViewById(R.id.spinner_doituong_sort);
            rcvDoiTuong = layoutQuyDinhContainer.findViewById(R.id.rcv_doi_tuong);
            layoutChiTietContainer = layoutQuyDinhContainer.findViewById(R.id.layout_chi_tiet_container);

            // Tìm TextView bên trong layout chi tiết
            tvDetailTitle = layoutQuyDinhContainer.findViewById(R.id.tv_detail_title);
            tvHanhVi = layoutQuyDinhContainer.findViewById(R.id.tv_hanhvi);
            tvHinhPhat = layoutQuyDinhContainer.findViewById(R.id.tv_hinhphat);
        }

        // 3. LayoutManager
        dvRecycleView.setLayoutManager(new LinearLayoutManager(getContext()));
        tvRecycleView.setLayoutManager(new LinearLayoutManager(getContext()));

        // 4. Load dữ liệu
        initDongVatData();
        initThucVatData();
        loadDongVatFromDatabase();
        loadThucVatFromDatabase();
        loadQuyDinhFromDatabase();

        // 5. Sự kiện chuyển Tab
        btnDv.setOnClickListener(v -> showDongVat());
        btnTv.setOnClickListener(v -> showThucVat());
        btnQd.setOnClickListener(v -> showQuyDinh());

        showDongVat(); // Mặc định hiện Động vật

        return view;
    }

    private void showQuyDinh() {
        dvRecycleView.setVisibility(View.GONE);
        tvRecycleView.setVisibility(View.GONE);
        if(layoutQuyDinhContainer != null) {
            layoutQuyDinhContainer.setVisibility(View.VISIBLE);
        }
        selectTab(btnQd, btnDv, btnTv);
    }

    private void updateDisplay(String target) {
        if (allQuyDinhData == null) return;

        // Tìm cái kho chứa nằm trong lòng cái NestedScrollView
        LinearLayout container = layoutQuyDinhContainer.findViewById(R.id.container_chi_tiet);
        container.removeAllViews(); // Dọn dẹp đồ cũ trước khi bày đồ mới

        boolean found = false;

        for (QuyDinh q : allQuyDinhData) {
            if (q.getDoiTuongTacDong() != null && q.getDoiTuongTacDong().equals(target)) {
                found = true;

                // 1. Lấy cái "khuôn mẫu" ra
                View rowView = getLayoutInflater().inflate(R.layout.item_quydinh_pair, null);

                // 2. Điền dữ liệu vào đúng ID bạn muốn
                TextView tvHv = rowView.findViewById(R.id.tv_hanhvi);
                TextView tvHp = rowView.findViewById(R.id.tv_hinhphat);

                tvHv.setText(q.getHanhVi());
                tvHp.setText(q.getHinhPhat());

                // 3. Dán nó vào trong cái bao chung
                container.addView(rowView);
            }
        }

        if (found) {
            layoutChiTietContainer.setVisibility(View.VISIBLE);
            if (dvRecycleView != null) dvRecycleView.setVisibility(View.GONE);
            tvDetailTitle.setText(target); // Tiêu đề nằm ngoài vòng lặp vì nó là duy nhất
        } else {
            layoutChiTietContainer.setVisibility(View.GONE);
            if (dvRecycleView != null) dvRecycleView.setVisibility(View.VISIBLE);
        }
    }

    private void setupSpinnerFilter() {
        if (spinnerDoiTuong == null) return;
        HashSet<String> filterSet = new HashSet<>();
        for (QuyDinh q : allQuyDinhData) {
            if(q.getDoiTuongTacDong() != null) filterSet.add(q.getDoiTuongTacDong());
        }
        List<String> spinnerList = new ArrayList<>(filterSet);
        spinnerList.add(0, "Chọn đối tượng bị tác động");

        ArrayAdapter<String> adapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_item, spinnerList);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerDoiTuong.setAdapter(adapter);

        spinnerDoiTuong.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position > 0) updateDisplay(spinnerList.get(position));
                else if (layoutChiTietContainer != null) layoutChiTietContainer.setVisibility(View.GONE);
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void loadQuyDinhFromDatabase() {
        Supabaseclient.getClient();
        Supabaseclient.api.getQuyDinh("*").enqueue(new Callback<List<QuyDinh>>() {
            @Override
            public void onResponse(Call<List<QuyDinh>> call, Response<List<QuyDinh>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    allQuyDinhData = response.body();
                    setupSpinnerFilter();
                }
            }
            @Override
            public void onFailure(Call<List<QuyDinh>> call, Throwable t) {}
        });
    }

    // --- GIỮ NGUYÊN LOGIC CŨ CHO ĐỘNG VẬT / THỰC VẬT ---

    private void selectTab(Button selectedBtn, Button unselectedBtn1, Button unselectedBtn2) {
        selectedBtn.setBackgroundResource(R.drawable.bg_chip_outline_selected);
        selectedBtn.setTypeface(null, Typeface.BOLD);
        selectedBtn.setPaintFlags(selectedBtn.getPaintFlags() | Paint.UNDERLINE_TEXT_FLAG);

        unselectedBtn1.setBackgroundResource(R.drawable.bg_chip_outline);
        unselectedBtn1.setTypeface(null, Typeface.NORMAL);
        unselectedBtn1.setPaintFlags(unselectedBtn1.getPaintFlags() & (~Paint.UNDERLINE_TEXT_FLAG));

        unselectedBtn2.setBackgroundResource(R.drawable.bg_chip_outline);
        unselectedBtn2.setTypeface(null, Typeface.NORMAL);
        unselectedBtn2.setPaintFlags(unselectedBtn2.getPaintFlags() & (~Paint.UNDERLINE_TEXT_FLAG));
    }

    private void showDongVat() {
        dvRecycleView.setVisibility(View.VISIBLE);
        tvRecycleView.setVisibility(View.GONE);
        if(layoutQuyDinhContainer != null) layoutQuyDinhContainer.setVisibility(View.GONE);
        selectTab(btnDv, btnTv, btnQd);
    }

    private void showThucVat() {
        dvRecycleView.setVisibility(View.GONE);
        tvRecycleView.setVisibility(View.VISIBLE);
        if(layoutQuyDinhContainer != null) layoutQuyDinhContainer.setVisibility(View.GONE);
        selectTab(btnTv, btnDv, btnQd);
    }

    private void initDongVatData() {
        dvGroupList = new ArrayList<>();
        ArrayList<dv_information> dvOfflineItems = new ArrayList<>();
        dvOfflineItems.add(new dv_information(R.drawable.dv_meorung, "Nhóm IB", "Mèo rừng", "Với bộ lông đốm hoa rực rỡ và thân hình nhỏ nhắn, Mèo rừng không chỉ là loài thú quý hiếm mà còn là \"dũng sĩ\" diệt chuột bảo vệ mùa màng. Dù mỗi lứa chỉ sinh 2-4 con và nuôi con rất cẩn mật, chúng đang bị săn lùng ráo riết để lấy da lông và làm dược liệu. Hãy dừng ngay việc săn bắt và thương mại trái phép để bảo vệ người bạn nhỏ hữu ích này của hệ sinh thái!"));
        dvOfflineItems.add(new dv_information(R.drawable.dv_culinho, "Nhóm IB", "Culi Nhỏ", "Cu li nhỏ với bộ lông vàng nhạt, tai nhỏ và đôi mắt nâu to tròn lặng lẽ sống về đêm giữa tán rừng. Mỗi năm chỉ sinh 1–2 con, chúng rất dễ tổn thương trước nạn buôn bán và mất môi trường sống. Giữ rừng và nói không với thú nuôi hoang dã là cách để đôi mắt ấy còn sáng trong bóng đêm."));
        dvOfflineItems.add(new dv_information(R.drawable.dv_raica , "Nhóm IB", "Rái cá Vuốt bé", "Rái cá vuốt bé với đầu tròn, mũi ngắn và bộ lông xám mềm, phần cằm sáng hơn như nụ cười hiền của sông nước. Sống theo nhóm và gắn bó gia đình, chúng phụ thuộc vào nguồn nước sạch để tồn tại. Khi dòng nước mất đi sự sống, tiếng đùa vui của chúng cũng dần lặng im."));
        dvOfflineItems.add(new dv_information(R.drawable.dv_caymuc , "Nhóm IB", "Cầy mực", "Cầy mực có dáng như mèo với bộ lông đen dày, mặt sáng hơn và đôi tai nhỏ chóp trắng, đặc biệt mang mùi hương bắp rang bơ rất riêng. Sống trên cây và sinh sản ít, chúng góp phần phát tán hạt giống cho rừng. Khi rừng thưa dần, hương thơm ấy cũng khó còn vương lại trong tự nhiên."));
        dvOfflineItems.add(new dv_information(R.drawable.dv_vuondenmavang, "Nhóm IB", "Vượn đen má vàng", "Vượn đen má vàng gây ấn tượng với khuôn mặt hai màu đen, vàng; con đực lông đen với hai má vàng, con cái vàng với chỏm đen, còn con non dưới 18 tháng cũng mang màu vàng. Sống theo cặp và sinh sản rất ít, tiếng hót vang xa của chúng từng là âm thanh đánh thức cả khu rừng mỗi sớm. Nếu rừng im tiếng, có lẽ chúng ta cũng đang đánh mất một phần ký ức sống của thiên nhiên."));
        dvOfflineItems.add(new dv_information(R.drawable.dv_galoitrang, "Nhóm IB", "Gà lôi trắng", "Gà lôi trắng khoác áo lông trắng tinh trên lưng, bụng đen bóng, chim mái nâu duyên dáng với mào cong và đôi chân đỏ. Chúng sống thành đàn nhỏ bên khe suối và rừng thưa, mỗi năm sinh vài lứa trứng trắng ngà. Nếu rừng dần mất đi, những bước chân nhỏ bé và tiếng gáy trong trẻo ấy sẽ chẳng còn nơi để vang vọng."));

        dvOfflineItems.add(new dv_information(R.drawable.dv_niecmovan, "Nhóm IB", "Niệc mỏ vằn", "Niệc mỏ vằn với bộ lông đen điểm đuôi trắng tuyết, chim trống nổi bật với mảng da vàng nhạt trên đầu và cổ, chim mái có da đỏ quanh mắt và xanh ở cổ họng. Chúng thường di chuyển theo cặp hoặc đàn nhỏ, bay lượn giữa các cây ăn quả, sinh 1–3 trứng mỗi lứa từ tháng 1 đến 8. Giữ gìn rừng cây ăn quả chính là để những cánh chim này tiếp tục vỗ cánh tự do giữa thiên nhiên."));
        dvOfflineItems.add(new dv_information(R.drawable.dv_khiduoilon, "Nhóm IIB", "Khỉ đuôi lợn", "Khỉ đuôi lợn gây ấn tượng với chiếc đuôi ngắn đặc trưng và tập tính sống đàn gắn kết, mỗi năm chỉ sinh một con duy nhất để dồn hết tình yêu bảo bọc. Dù mẹ khỉ luôn ôm con không rời suốt kỳ nuôi dưỡng, chúng vẫn không thể thoát khỏi nỗi đau ly tán do nạn săn bắt và mất đi mái nhà xanh. Xin đừng để tình mẫu tử thiêng liêng ấy bị chia cắt, hãy bảo vệ chúng trước khi rừng già lặng tiếng gọi bầy."));
        dvOfflineItems.add(new dv_information(R.drawable.dv_chimcong, "Nhóm IB", "Chim công", "Trong rừng nhiệt đới, Công lục Việt Nam rực rỡ với bộ đuôi dài 1,5m ánh lục, xòe múa gọi bạn tình mỗi mùa sinh sản. Nhưng nạn săn bắt và mất rừng đang khiến vẻ đẹp ấy dần biến mất. Giữ lại chúng là giữ lại niềm kiêu hãnh của thiên nhiên Việt Nam."));
        dvOfflineItems.add(new dv_information(R.drawable.dv_tete, "Nhóm IB", "Tê tê", "Tê tê Java với thân thon, lưng gù và lớp vảy cứng nhọn như áo giáp tự nhiên, tê tê Java dùng móng dài đào tổ côn trùng và leo trèo khéo léo để tìm thức ăn. Sống lặng lẽ và sinh sản ít, chúng cần những cánh rừng yên tĩnh để tồn tại. Nếu rừng và đất hoang sơ biến mất, lớp vảy kiên cường ấy cũng chỉ còn trong ký ức."));
        dvOfflineItems.add(new dv_information(R.drawable.dv_dieuhoa, "Nhóm IIB", "Diều hoa", "Đặc trưng bởi tiếng kêu vang vọng và hoa văn tinh xảo trên cánh, chúng giúp kiểm soát các loài bò sát và động vật nhỏ. Chúng xây tổ bằng cành cây và lót lá tươi, tạo môi trường sạch sẽ cho chim non phát triển. Đừng chặt phá những cây cổ thụ bìa rừng; hãy để Diều hoa mãi cất tiếng hát vang giữa nắng vàng."));

        dvOfflineItems.add(new dv_information(R.drawable.dv_khimatdo, "Nhóm IIB", "Khỉ mặt đỏ", "Sở hữu khuôn mặt đỏ rực đặc trưng và tính cách trầm lặng, Khỉ mặt đỏ thường sống thành đàn bền chặt nơi rừng sâu, mỗi lứa chỉ sinh duy nhất một con sau 6 tháng mang nặng đẻ đau. Dù mẹ khỉ luôn ôm chặt, bảo vệ con non trước mọi hiểm nguy, nhưng chúng chẳng thể tự vệ trước những cạm bẫy tàn khốc của con người. Xin đừng để tiếng kêu cứu của chúng rơi vào thinh lặng, hãy bảo vệ Khỉ mặt đỏ để những đứa con của đại ngàn không bao giờ phải lìa xa vòng tay mẹ."));


        dvGroupList.add(new dv_group("Động vật có tại trung tâm", dvOfflineItems));
        dvRecycleView.setAdapter(new dv_Group_Adapter(dvGroupList, getContext()));
    }

    private void initThucVatData() {
        tvGroupList = new ArrayList<>();
        ArrayList<thucVat_information> tvOfflineItems = new ArrayList<>();
//        tvOfflineItems.add(new thucVat_information(R.drawable.tv_kienkien, "Nhóm IA", "Kiền kiền", "Đây là loài cây gỗ lớn đặc hữu, có thân thẳng tắp và khả năng chịu đựng giông bão cực kỳ ấn tượng giữa biển khơi và núi cao. Với thớ gỗ siêu bền, không bị mối mọt, Kiền kiền đóng vai trò là. 'Bộ khung' vững chãi giúp giữ đất, ngăn xói mòn và bảo vệ hệ sinh thái rừng hải đảo. Đừng vì phong trào dùng thân cây làm nọc tiêu nhất thời mà bức tử những cánh rừng nguyên sinh; hãy bảo vệ Kiền kiền để loài cây kiên cường này mãi là biểu tượng của sức sống và sự giàu có của vùng đất Phú Quốc."));
        tvOfflineItems.add(new thucVat_information(R.drawable.tv_godo, "Nhóm IIA", "Gõ đỏ", "oài cây này có phần gốc phình to thành củ khổng lồ nửa chìm nửa nổi, tích trữ hoạt chất Rotundin giúp an thần và trị mất ngủ tuyệt vời. Chúng là những \"bình chứa\" dưỡng chất kiên cường, tồn tại qua những mùa khô hạn khắc nghiệt nhất của núi rừng. Đừng tận thu những củ bình vôi lâu năm; hãy để chúng tiếp tục lớn lên như những chứng nhân của thời gian."));
//        tvOfflineItems.add(new thucVat_information(R.drawable.tv_tramkienkien, "Nhóm IIA", "Trâm kiền kiền", "Đây là loài cây gỗ lớn đặc hữu, có thân thẳng tắp và khả năng chịu đựng giông bão cực kỳ ấn tượng giữa biển khơi và núi cao. Với thớ gỗ siêu bền, không bị mối mọt, Kiền kiền đóng vai trò là \"bộ khung\" vững chãi giúp giữ đất, ngăn xói mòn và bảo vệ hệ sinh thái rừng hải đảo. Đừng vì phong trào dùng thân cây làm nọc tiêu nhất thời mà bức tử những cánh rừng nguyên sinh."));
        tvOfflineItems.add(new thucVat_information(R.drawable.tv_tramtrang, "Nhóm IIA", "Trâm trắng", "Những tán lá nhỏ bé ấy không chỉ che chở muôn loài, mà còn là hơi thở dịu dàng của thiên nhiên đang dần mong manh.Khi con người quên đi giá trị của nó, trâm trăng cũng lặng lẽ mất dần, như một lời nhắc buồn về sự đánh đổi."));
        tvOfflineItems.add(new thucVat_information(R.drawable.tv_mopladep, "Nhóm IIA", "Móp lá đẹp", "Móp lá đẹp mang một vẻ giản dị nhưng đầy cuốn hút, từng chiếc lá cong nhẹ như ôm lấy không gian xung quanh. Giữa thiên nhiên đang dần đổi thay, nó vẫn âm thầm góp phần giữ lại sắc xanh dịu dàng cho đất trời."));
        tvOfflineItems.add(new thucVat_information(R.drawable.tv_trungvang, "Nhóm IIA", "Trứng vàng", "Khi thiên nhiên bị xâm hại, “trứng vàng” cũng dần biến mất, mang theo hy vọng của nhiều loài. Giữ gìn chúng hôm nay chính là bảo vệ những mầm sống cho ngày mai."));
        tvOfflineItems.add(new thucVat_information(R.drawable.tv_limvang, "Nhóm IIA", "Lim vàng", "Lim vàng đứng trầm mặc giữa rừng sâu, thân gỗ vững chãi như gìn giữ ký ức của thời gian. Từng tán lá xanh không chỉ tạo bóng mát, mà còn nuôi dưỡng cả một hệ sinh thái âm thầm phía dưới. Nhưng vì nạn chặt phá rừng, khai thác gỗ quý và đất rừng bị thu hẹp, lim vàng đang dần thưa vắng qua từng năm."));
        tvOfflineItems.add(new thucVat_information(R.drawable.tv_nhamoi, "Nhóm IIA", "Nhá môi", "Dù nhỏ bé, nó vẫn góp phần giữ đất, giữ ẩm và nuôi dưỡng sự sống xung quanh." +
                "Thế nhưng do môi trường bị thay đổi, đất bị xáo trộn và sự tác động của con người, loài này đang dần biến mất."));
        tvOfflineItems.add(new thucVat_information(R.drawable.tv_dahoai, "Nhóm IIA", "Dạ hoại", "Dạ hoại nở hoa lặng lẽ trong bóng tối, mang theo vẻ đẹp huyền bí mà ít ai kịp nhìn thấy.Giữ lại dạ hoại hôm nay là giữ lại một nét đẹp mong manh của thiên nhiên khi đêm xuống."));
        tvGroupList.add(new thucvat_group("Thực vật có tại trung tâm", tvOfflineItems));
        tvRecycleView.setAdapter(new thucvat_group_Adapter(tvGroupList, getContext()));
    }

    private void loadDongVatFromDatabase() {
        Supabaseclient.getClient();
        Supabaseclient.api.getSinhVatByType("eq.Động vật", "*").enqueue(new Callback<List<Sinhvat>>() {
            @Override
            public void onResponse(Call<List<Sinhvat>> call, Response<List<Sinhvat>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Sinhvat> dbData = response.body();
                    ArrayList<dv_information> dbItems = new ArrayList<>();
                    for (Sinhvat sv : dbData) {
                        dbItems.add(new dv_information(sv.getHinh1(), "Nhóm " + sv.getCapdoquyhiem(), sv.getTenloai(), sv.getDacdiem()));
                    }
                    if (!dbItems.isEmpty()) {
                        dvGroupList.add(new dv_group("Các loài động vật được bảo vệ nghiêm", dbItems));
                        dvRecycleView.getAdapter().notifyDataSetChanged();
                    }
                }
            }
            @Override
            public void onFailure(Call<List<Sinhvat>> call, Throwable t) {}
        });
    }

    private void loadThucVatFromDatabase() {
        Supabaseclient.getClient();
        Supabaseclient.api.getSinhVatByType("eq.Thực vật", "*").enqueue(new Callback<List<Sinhvat>>() {
            @Override
            public void onResponse(Call<List<Sinhvat>> call, Response<List<Sinhvat>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Sinhvat> dbData = response.body();
                    ArrayList<thucVat_information> dbItems = new ArrayList<>();
                    for (Sinhvat sv : dbData) {
                        dbItems.add(new thucVat_information(sv.getHinh1(), "Nhóm " + sv.getCapdoquyhiem(), sv.getTenloai(), sv.getDacdiem()));
                    }
                    if (!dbItems.isEmpty()) {
                        tvGroupList.add(new thucvat_group("Các loài thực vật được bảo vệ nghiêm", dbItems));
                        tvRecycleView.getAdapter().notifyDataSetChanged();
                    }
                }
            }
            @Override
            public void onFailure(Call<List<Sinhvat>> call, Throwable t) {}
        });
    }
    // Thêm hàm này vào cuối class knowFragment
    public void showDetailDialog(String tenLoai, String nhomQuyHiem, String moTa, Object hinhAnh) {
        android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(requireContext());
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_detail_sinhvat, null);

        ImageView ivImage = dialogView.findViewById(R.id.iv_detail_image);
        TextView tvName = dialogView.findViewById(R.id.tv_detail_name);
        TextView tvGroup = dialogView.findViewById(R.id.tv_detail_group);
        TextView tvDesc = dialogView.findViewById(R.id.tv_detail_desc);
        Button btnClose = dialogView.findViewById(R.id.btn_close_detail);

        // Gắn chữ
        tvName.setText(tenLoai);
        tvGroup.setText(nhomQuyHiem);
        tvDesc.setText(moTa);

        // Gắn hình ảnh (xử lý cả ảnh Offline trong máy và ảnh Online từ Supabase)
        if (hinhAnh instanceof Integer) {
            // Nếu là ảnh offline (R.drawable...)
            ivImage.setImageResource((Integer) hinhAnh);
        } else if (hinhAnh instanceof String) {
            // Nếu là ảnh online (Link từ web)
            // Khuyên dùng thư viện Glide hoặc Picasso để load mượt. Nếu bạn đã cài Glide thì bỏ comment dòng dưới:
            // Glide.with(requireContext()).load((String) hinhAnh).into(ivImage);
        }

        android.app.AlertDialog dialog = builder.setView(dialogView).create();

        // Làm bo góc cho đẹp (tùy chọn)
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        }

        btnClose.setOnClickListener(v -> dialog.dismiss());
        dialog.show();
    }
}