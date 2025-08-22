package com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.DefaultFilterLevelBean;
import java.util.ArrayList;
import java.util.List;

public class OwnerDefaultFilterLevelResult {
    @SerializedName("filter_level_list")
    private List<DefaultFilterLevelBean> filterLevelBeanList = new ArrayList();

    public List<DefaultFilterLevelBean> getFilterLevelBeanList() {
        return this.filterLevelBeanList;
    }

    public void setFilterLevelBeanList(List<DefaultFilterLevelBean> list) {
        this.filterLevelBeanList = list;
    }
}
