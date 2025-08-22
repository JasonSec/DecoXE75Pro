package com.tplink.tpm5.component.more.camerasecurity.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class AutoBlockBean {
    private Boolean enable;
    @SerializedName("trigger_client_list")
    private List<CameraClientBean> triggerClientList;

    public AutoBlockBean() {
    }

    public AutoBlockBean(Boolean bool, List<CameraClientBean> list) {
        this.enable = bool;
        this.triggerClientList = list;
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public List<CameraClientBean> getTriggerClientList() {
        return this.triggerClientList;
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public void setTriggerClientList(List<CameraClientBean> list) {
        this.triggerClientList = list;
    }
}
