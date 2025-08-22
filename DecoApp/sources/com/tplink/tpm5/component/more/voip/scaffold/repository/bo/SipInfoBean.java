package com.tplink.tpm5.component.more.voip.scaffold.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class SipInfoBean {
    @SerializedName("enable")
    private Boolean enable;
    @SerializedName("fxs_list")
    private List<FxsBean> fxsList;
    @SerializedName("max_count")
    private Integer maxCount;

    public SipInfoBean(boolean z10) {
        this.enable = Boolean.valueOf(z10);
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public List<FxsBean> getFxsList() {
        return this.fxsList;
    }

    public Integer getMaxCount() {
        return this.maxCount;
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public void setFxsList(List<FxsBean> list) {
        this.fxsList = list;
    }

    public void setMaxCount(Integer num) {
        this.maxCount = num;
    }
}
