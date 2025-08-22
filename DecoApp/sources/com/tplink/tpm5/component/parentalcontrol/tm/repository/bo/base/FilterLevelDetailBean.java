package com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class FilterLevelDetailBean implements Serializable {
    @SerializedName("categories_list")
    private List<String> categoryList = new ArrayList();
    @SerializedName("website_list")
    private List<String> websiteList = new ArrayList();

    public List<String> getCategoryList() {
        return this.categoryList;
    }

    public List<String> getWebsiteList() {
        return this.websiteList;
    }

    public void setCategoryList(List<String> list) {
        this.categoryList = list;
    }

    public void setWebsiteList(List<String> list) {
        this.websiteList = list;
    }
}
