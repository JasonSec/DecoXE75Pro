package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

public class DpiAppLimitBean {
    @SerializedName("enable")
    private Boolean enable;
    @SerializedName("limit_list")
    private List<DpiAppLimitItemBean> limitList;

    public DpiAppLimitBean() {
    }

    public DpiAppLimitBean(DpiAppLimitBean dpiAppLimitBean) {
        this.enable = Boolean.valueOf(dpiAppLimitBean.isEnable());
        this.limitList = new ArrayList(dpiAppLimitBean.getLimitList());
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public List<DpiAppLimitItemBean> getLimitList() {
        return this.limitList;
    }

    public boolean isEnable() {
        Boolean bool = this.enable;
        return bool != null && bool.booleanValue();
    }

    public void setEnable(boolean z10) {
        this.enable = Boolean.valueOf(z10);
    }

    public void setLimitList(List<DpiAppLimitItemBean> list) {
        this.limitList = list;
    }
}
