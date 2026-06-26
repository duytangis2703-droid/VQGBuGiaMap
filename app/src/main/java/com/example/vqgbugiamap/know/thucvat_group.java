package com.example.vqgbugiamap.know;

import java.util.List;

public class thucvat_group {

    // 1. Tên nhóm thực vật (ví dụ: "Quý hiếm nhóm 1") - Bắt buộc phải là String
    private String nameGroup;

    // 2. Danh sách các loài thực vật thuộc nhóm này
    private List<thucVat_information> mListThucvatInformation;

    /**
     * Constructor - Khởi tạo nhóm thực vật
     *
     * @param nameGroup               Tên nhóm
     * @param mListThucvatInformation Danh sách loài thực vật trong nhóm
     */
    public thucvat_group(String nameGroup, List<thucVat_information> mListThucvatInformation) {
        this.nameGroup = nameGroup;
        this.mListThucvatInformation = mListThucvatInformation;
    }

    // --- GETTER VÀ SETTER ---

    public String getNameGroup() {
        return nameGroup;
    }

    public void setNameGroup(String nameGroup) {
        this.nameGroup = nameGroup;
    }

    public List<thucVat_information> getmListThucvatInformation() {
        return mListThucvatInformation;
    }

    public void setmListThucvatInformation(List<thucVat_information> mListThucvatInformation) {
        this.mListThucvatInformation = mListThucvatInformation;
    }
}