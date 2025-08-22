package com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPBlockStatus;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.typeadapter.FilterCategoryTypeAdapter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DefaultFilterLevelDetailBean {
    @SerializedName("categories_list")
    @JsonAdapter(FilterCategoryTypeAdapter.class)
    private Map<String, EnumTMPBlockStatus> categoriesStatusMap = new HashMap();
    @SerializedName("website_list")
    private List<String> websiteList = new ArrayList();

    public Map<String, EnumTMPBlockStatus> getCategoriesStatusMap() {
        return this.categoriesStatusMap;
    }

    public List<String> getWebsiteList() {
        return this.websiteList;
    }

    public void setCategoriesStatusMap(Map<String, EnumTMPBlockStatus> map) {
        this.categoriesStatusMap = map;
    }

    public void setWebsiteList(List<String> list) {
        this.websiteList = list;
    }
}
