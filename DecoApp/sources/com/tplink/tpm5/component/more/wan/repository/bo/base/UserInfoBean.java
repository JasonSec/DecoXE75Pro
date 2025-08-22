package com.tplink.tpm5.component.more.wan.repository.bo.base;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsIpAccountBean;
import java.io.Serializable;

public class UserInfoBean implements Serializable, Cloneable {
    private static final long serialVersionUID = -8180928871302855929L;
    @SerializedName("auto_config")
    private Boolean autoConfig;
    @JsonAdapter(Base64TypeAdapter.class)
    private String password;
    @JsonAdapter(Base64TypeAdapter.class)
    private String username;
    @SerializedName("vpn_server")
    private String vpnServer;

    public UserInfoBean() {
    }

    public UserInfoBean(QsIpAccountBean qsIpAccountBean) {
        this.username = qsIpAccountBean.getUsername();
        this.password = qsIpAccountBean.getPassword();
        this.vpnServer = qsIpAccountBean.getVpnServer();
    }

    public UserInfoBean(String str, String str2, String str3) {
        this.username = str;
        this.password = str2;
        this.vpnServer = str3;
    }

    public Boolean getAutoConfig() {
        return this.autoConfig;
    }

    public String getPassword() {
        return this.password;
    }

    public String getUsername() {
        return this.username;
    }

    public String getVpnServer() {
        return this.vpnServer;
    }

    public void setAutoConfig(Boolean bool) {
        this.autoConfig = bool;
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public void setUsername(String str) {
        this.username = str;
    }

    public void setVpnServer(String str) {
        this.vpnServer = str;
    }
}
