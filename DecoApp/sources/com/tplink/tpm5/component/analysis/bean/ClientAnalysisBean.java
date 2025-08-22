package com.tplink.tpm5.component.analysis.bean;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.util.extensions.b;

public class ClientAnalysisBean {
    @SerializedName("interface")
    private String interfaceType;
    private boolean online;
    @SerializedName("speed_limit_enable")
    private Boolean speedLimitEnable;
    private String type;

    public ClientAnalysisBean() {
    }

    public ClientAnalysisBean(ClientBean clientBean) {
        this.type = b.Q(clientBean);
        this.online = clientBean.isOnline();
        this.interfaceType = clientBean.getInterfaceType();
        if (clientBean.getSpeedLimit() != null) {
            this.speedLimitEnable = Boolean.valueOf(clientBean.getSpeedLimit().isEnable());
        }
    }

    public String getInterfaceType() {
        return this.interfaceType;
    }

    public Boolean getSpeedLimitEnable() {
        return this.speedLimitEnable;
    }

    public String getType() {
        return this.type;
    }

    public boolean isOnline() {
        return this.online;
    }

    public void setInterfaceType(String str) {
        this.interfaceType = str;
    }

    public void setOnline(boolean z10) {
        this.online = z10;
    }

    public void setSpeedLimitEnable(Boolean bool) {
        this.speedLimitEnable = bool;
    }

    public void setType(String str) {
        this.type = str;
    }
}
