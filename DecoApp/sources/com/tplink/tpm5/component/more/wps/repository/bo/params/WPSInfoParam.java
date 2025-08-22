package com.tplink.tpm5.component.more.wps.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.wps.repository.bo.WPSBean;
import java.util.List;

public class WPSInfoParam {
    private Boolean enable;
    @SerializedName("wps_list")
    private List<WPSBean> wpsBeanList;

    public Boolean getEnable() {
        return this.enable;
    }

    public List<WPSBean> getWpsBeanList() {
        return this.wpsBeanList;
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public void setWpsBeanList(List<WPSBean> list) {
        this.wpsBeanList = list;
    }
}
