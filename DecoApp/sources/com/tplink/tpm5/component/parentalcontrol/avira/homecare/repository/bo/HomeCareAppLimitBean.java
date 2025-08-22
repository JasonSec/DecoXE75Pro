package com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

public class HomeCareAppLimitBean {
    private Boolean enable;
    @SerializedName("limit_list")
    private List<HomeCareAppLimitItemBean> limitList;

    public HomeCareAppLimitBean() {
    }

    public HomeCareAppLimitBean(HomeCareAppLimitBean homeCareAppLimitBean) {
        this.enable = Boolean.valueOf(homeCareAppLimitBean.isEnable());
        this.limitList = new ArrayList(homeCareAppLimitBean.getLimitList());
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public List<HomeCareAppLimitItemBean> getLimitList() {
        return this.limitList;
    }

    public boolean isEnable() {
        Boolean bool = this.enable;
        return bool != null && bool.booleanValue();
    }

    public void setEnable(boolean z10) {
        this.enable = Boolean.valueOf(z10);
    }

    public void setLimitList(List<HomeCareAppLimitItemBean> list) {
        this.limitList = list;
    }
}
