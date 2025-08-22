package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

public class DpiFilterCategoryBean implements Serializable {
    @SerializedName("app_list")
    private List<Integer> appList;
    @SerializedName("category_list")
    private List<Integer> categoryList;

    public DpiFilterCategoryBean() {
    }

    public DpiFilterCategoryBean(List<Integer> list, List<Integer> list2) {
        this.categoryList = list;
        this.appList = list2;
    }

    public List<Integer> getAppList() {
        return this.appList;
    }

    public List<Integer> getCategoryList() {
        return this.categoryList;
    }

    public void setAppList(List<Integer> list) {
        this.appList = list;
    }

    public void setCategoryList(List<Integer> list) {
        this.categoryList = list;
    }
}
