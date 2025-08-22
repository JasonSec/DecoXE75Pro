package com.tplink.tpm5.component.analysis.bean;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import rd.b;

public class VPNClientAnalysisBean {
    @SerializedName("vpn_client")
    private VPNClientDetailsBean vpnClient;

    public static class VPNClientDetailsBean {
        @SerializedName("access_permission")
        private String accessPermission;
        @SerializedName("client_list")
        private List<VPNClientDetailBean> clientList;
        @SerializedName("vpn_server_list")
        private List<VPNServerDetailBean> serverList;

        public VPNClientDetailsBean() {
        }

        public VPNClientDetailsBean(String str, List<VPNClientDetailBean> list, List<VPNServerDetailBean> list2) {
            this.accessPermission = str;
            this.clientList = list;
            this.serverList = list2;
        }

        public String getAccessPermission() {
            return this.accessPermission;
        }

        public List<VPNClientDetailBean> getClientList() {
            return this.clientList;
        }

        public List<VPNServerDetailBean> getServerList() {
            return this.serverList;
        }

        public void setAccessPermission(String str) {
            this.accessPermission = str;
        }

        public void setClientList(List<VPNClientDetailBean> list) {
            this.clientList = list;
        }

        public void setServerList(List<VPNServerDetailBean> list) {
            this.serverList = list;
        }
    }

    public VPNClientAnalysisBean() {
        this.vpnClient = new VPNClientDetailsBean();
    }

    public VPNClientAnalysisBean(String str, List<VPNClientDetailBean> list, List<VPNServerDetailBean> list2) {
        this.vpnClient = new VPNClientDetailsBean(str, list, list2);
    }

    public String getAccessPermission() {
        return this.vpnClient.getAccessPermission();
    }

    public List<VPNClientDetailBean> getClientList() {
        return this.vpnClient.getClientList();
    }

    public List<VPNServerDetailBean> getServerList() {
        return this.vpnClient.getServerList();
    }

    public VPNClientDetailsBean getVpnClient() {
        return this.vpnClient;
    }

    public void setAccessPermission(String str) {
        this.vpnClient.setAccessPermission(str);
    }

    public void setClientList(List<VPNClientDetailBean> list) {
        this.vpnClient.setClientList(list);
    }

    public void setServerList(List<VPNServerDetailBean> list) {
        this.vpnClient.setServerList(list);
    }

    public void setVpnClient(VPNClientDetailsBean vPNClientDetailsBean) {
        this.vpnClient = vPNClientDetailsBean;
    }

    public String toString() {
        return b.a().z(this);
    }
}
