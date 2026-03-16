package com.example.vqgbugiamap.suggest;

import java.util.List;

public class suggest_head_item {
    private String suggestId;
    List<suggest_alb_item> AlbList;

    public suggest_head_item(String suggestId, List<suggest_alb_item> AlbList) {

        this.suggestId = suggestId;
        this.AlbList= AlbList;
    }
     String SuggestId() {
        return suggestId;
    }


    List<suggest_alb_item> AlbList() {
        return AlbList;
    }


}

