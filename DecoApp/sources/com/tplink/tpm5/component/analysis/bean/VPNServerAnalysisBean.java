package com.tplink.tpm5.component.analysis.bean;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import rd.b;

public class VPNServerAnalysisBean {
    @SerializedName("vpn_server")
    List<VPNServerDetailBean> vpnServer;

    public VPNServerAnalysisBean(List<VPNServerDetailBean> list) {
        this.vpnServer = list;
    }

    public List<VPNServerDetailBean> getVpnServer() {
        return this.vpnServer;
    }

    public void setVpnServer(List<VPNServerDetailBean> list) {
        this.vpnServer = list;
    }

    public String toString() {
        return b.a().z(this);
    }
}
