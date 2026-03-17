package com.example.vqgbugiamap.know;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.vqgbugiamap.R;

import java.util.List;

/**
 * Adapter CON cho danh sách LOÀI ĐỘNG VẬT bên trong 1 nhóm
 * Mỗi item hiển thị thẻ CardView: ảnh loài + thông tin chi tiết (tên, đặc điểm, thức ăn,...)
 * Adapter này được sử dụng bên trong dv_Group_Adapter (Adapter CHA)
 */
public class dv_information_Adapter extends RecyclerView.Adapter<dv_information_Adapter.ViewHolder> {

    // Danh sách loài động vật trong nhóm
    List<dv_information> mListDvInformation;
    Context context;

    /**
     * Constructor - Nhận danh sách loài và context
     * @param mListDvInformation Danh sách loài cần hiển thị
     * @param context            Context từ Activity/Fragment
     */
    public dv_information_Adapter(List<dv_information> mListDvInformation, Context context) {
        this.mListDvInformation = mListDvInformation;
        this.context = context;
    }

    @NonNull
    @Override
    public dv_information_Adapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflate layout 1 thẻ loài ĐV từ know_dv_layout.xml
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.know_dv_layout, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        // Gán dữ liệu loài ĐV vào các view trong thẻ
        holder.imgDv.setImageResource(mListDvInformation.get(position).dv_view);          // Ảnh loài
        holder.Dv_name.setText(mListDvInformation.get(position).dv_name);                 // Nhãn "Tên:"
        holder.Dv_name_text.setText(mListDvInformation.get(position).dv_name_text);       // Tên loài
        holder.Dv_feature.setText(mListDvInformation.get(position).dv_features);          // Nhãn "Đặc điểm:"
        holder.Dv_feature_text.setText(mListDvInformation.get(position).dv_features_text);// Mô tả đặc điểm
        holder.Dv_feeding.setText(mListDvInformation.get(position).dv_feeding);           // Nhãn "Thức ăn:"
        holder.Dv_feeding_text.setText(mListDvInformation.get(position).dv_feeding_text); // Mô tả thức ăn
        holder.Dv_role.setText(mListDvInformation.get(position).dv_role);                 // Nhãn "Vai trò:"
        holder.Dv_role_text.setText(mListDvInformation.get(position).dv_role_text);       // Mô tả vai trò
        holder.Dv_bonding.setText(mListDvInformation.get(position).dv_bonding);           // Nhãn "Sinh sản:"
        holder.Dv_bonding_text.setText(mListDvInformation.get(position).dv_bonding_text); // Mô tả sinh sản
    }

    @Override
    public int getItemCount() {
        return mListDvInformation.size();
    }

    /**
     * ViewHolder - Giữ tham chiếu đến các view trong 1 thẻ loài ĐV
     * Gồm: ảnh loài + 5 cặp nhãn-giá trị
     */
    public class ViewHolder extends RecyclerView.ViewHolder {
        // Ảnh loài ĐV (ShapeableImageView - hỗ trợ bo góc)
        com.google.android.material.imageview.ShapeableImageView imgDv;

        // 5 cặp nhãn-giá trị: Tên, Đặc điểm, Thức ăn, Vai trò, Sinh sản
        TextView Dv_name;          // Nhãn "Tên:"
        TextView Dv_name_text;     // Giá trị tên loài
        TextView Dv_feature;       // Nhãn "Đặc điểm:"
        TextView Dv_feature_text;  // Giá trị đặc điểm
        TextView Dv_feeding;       // Nhãn "Thức ăn:"
        TextView Dv_feeding_text;  // Giá trị thức ăn
        TextView Dv_role;          // Nhãn "Vai trò:"
        TextView Dv_role_text;     // Giá trị vai trò
        TextView Dv_bonding;       // Nhãn "Sinh sản:"
        TextView Dv_bonding_text;  // Giá trị sinh sản

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            // Tìm và liên kết tất cả view trong thẻ
            imgDv = itemView.findViewById(R.id.dv_view1);
            Dv_name = itemView.findViewById(R.id.dv_name);
            Dv_name_text = itemView.findViewById(R.id.dv_name_text);
            Dv_feature = itemView.findViewById(R.id.dv_features);
            Dv_feature_text = itemView.findViewById(R.id.dv_feature_text);
            Dv_feeding = itemView.findViewById(R.id.dv_feeding);
            Dv_feeding_text = itemView.findViewById(R.id.dv_feeding_text);
            Dv_role = itemView.findViewById(R.id.dv_role);
            Dv_role_text = itemView.findViewById(R.id.dv_role_text);
            Dv_bonding = itemView.findViewById(R.id.dv_bonding);
            Dv_bonding_text = itemView.findViewById(R.id.dv_bonding_text);
        }
    }
}
