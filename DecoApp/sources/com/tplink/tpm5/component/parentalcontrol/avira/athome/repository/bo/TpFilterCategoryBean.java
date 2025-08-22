package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class TpFilterCategoryBean {
    @SerializedName("categories_list")
    private List<String> categoryList;

    public List<String> getCategoryList() {
        return this.categoryList;
    }

    public void setCategoryList(List<String> list) {
        this.categoryList = list;
    }
}
