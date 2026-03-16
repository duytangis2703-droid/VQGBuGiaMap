package com.example.vqgbugiamap.know;

import java.util.ArrayList;
import java.util.List;

public class dv_group {
    String dv_Group;

    List<dv_information> mListDvInf;

    public List<dv_information> getmListDvatInf() {return mListDvInf;}

    public void setmListDvatInf(List<dv_information> mListDvatInf) {this.mListDvInf = mListDvatInf;}

    public dv_group(String dv_Group, ArrayList<dv_information> dv_Nhom_1) {this.dv_Group = dv_Group;}

    public String getDv_Group() {return dv_Group;}

    public void setDv_Group(String dv_Group) {this.dv_Group = dv_Group;}
    List<dv_information> getmListDvInf() {
        return mListDvInf;
    }
}
