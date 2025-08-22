package com.tplink.tpm5.component.quicksetup.repository.bo;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import com.tplink.tpm5.component.more.wan.repository.bo.base.UserInfoBean;
import java.io.Serializable;

public class QsIpAccountBean implements Serializable {
    private static final long serialVersionUID = 2900903515070585533L;
    @SerializedName("auto_config")
    private Boolean autoConfig;
    @JsonAdapter(Base64TypeAdapter.class)
    private String password;
    @JsonAdapter(Base64TypeAdapter.class)
    private String username;
    @SerializedName("username_append")
    private UsernameAppendBean usernameAppendBean;
    @SerializedName("vpn_server")
    private String vpnServer;

    public static class UsernameAppendBean implements Serializable {
        private static final long serialVersionUID = -4088910591094530697L;
        @SerializedName("access_number")
        @JsonAdapter(Base64TypeAdapter.class)
        private String accessNumber;
        @SerializedName("co_user_number")
        @JsonAdapter(Base64TypeAdapter.class)
        private String coUserNumber;
        @SerializedName("connection_identifier")
        @JsonAdapter(Base64TypeAdapter.class)
        private String connectionIdentifier;

        public UsernameAppendBean() {
        }

        public UsernameAppendBean(String str, String str2, String str3) {
            this.connectionIdentifier = str;
            this.accessNumber = str2;
            this.coUserNumber = str3;
        }

        public String getAccessNumber() {
            return this.accessNumber;
        }

        public String getCoUserNumber() {
            return this.coUserNumber;
        }

        public String getConnectionIdentifier() {
            return this.connectionIdentifier;
        }

        public void setAccessNumber(String str) {
            this.accessNumber = str;
        }

        public void setCoUserNumber(String str) {
            this.coUserNumber = str;
        }

        public void setConnectionIdentifier(String str) {
            this.connectionIdentifier = str;
        }
    }

    public QsIpAccountBean() {
    }

    public QsIpAccountBean(UserInfoBean userInfoBean) {
        if (userInfoBean != null) {
            this.username = userInfoBean.getUsername();
            this.password = userInfoBean.getPassword();
            this.vpnServer = userInfoBean.getVpnServer();
            this.autoConfig = userInfoBean.getAutoConfig();
        }
    }

    public QsIpAccountBean(String str, String str2) {
        this.username = str;
        this.password = str2;
    }

    public QsIpAccountBean(String str, String str2, String str3) {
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

    public UsernameAppendBean getUsernameAppendBean() {
        return this.usernameAppendBean;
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

    public void setUsernameAppendBean(UsernameAppendBean usernameAppendBean2) {
        this.usernameAppendBean = usernameAppendBean2;
    }

    public void setVpnServer(String str) {
        this.vpnServer = str;
    }
}
