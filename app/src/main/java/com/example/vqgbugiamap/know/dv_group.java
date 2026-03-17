package com.example.vqgbugiamap.know;

import java.util.ArrayList;
import java.util.List;

/**
 * Model đại diện cho một nhóm động vật (ví dụ: "Quý hiếm nhóm 1")
 * Mỗi nhóm chứa danh sách các loài động vật (dv_information)
 */
public class dv_group {
    // Tên nhóm động vật (ví dụ: "Quý hiếm nhóm 1")
    String dv_Group;

    // Danh sách các loài động vật thuộc nhóm này
    List<dv_information> mListDvInf;

    /**
     * Constructor - Khởi tạo nhóm động vật với tên nhóm và danh sách loài
     * @param dv_Group   Tên nhóm (ví dụ: "Động vật Nguy cấp nhóm 1")
     * @param dv_Nhom    Danh sách loài động vật trong nhóm
     */
    public dv_group(String dv_Group, ArrayList<dv_information> dv_Nhom) {
        this.dv_Group = dv_Group;
        this.mListDvInf = dv_Nhom;  // BUG FIX: Trước đây không lưu danh sách -> list luôn null
    }

    // Getter - Lấy danh sách loài
    public List<dv_information> getmListDvInf() { return mListDvInf; }

    // Setter - Cập nhật danh sách loài
    public void setmListDvatInf(List<dv_information> mListDvatInf) { this.mListDvInf = mListDvatInf; }

    // Getter - Lấy tên nhóm
    public String getDv_Group() { return dv_Group; }

    // Setter - Cập nhật tên nhóm
    public void setDv_Group(String dv_Group) { this.dv_Group = dv_Group; }
}
