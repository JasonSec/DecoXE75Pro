package com.tplink.tpm5.component.network.client.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class AccessControlModeBean implements Serializable {
    @SerializedName("access_control_mode")
    private String accessControlMode;
    @SerializedName("guest_network_access")
    private Boolean guestNetworkAccess;
    @SerializedName("new_device_notify")
    private Boolean newDeviceNotify;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Mode {
        public static final String BLOCK_LIST = "block_list";
        public static final String WHITE_LIST = "white_list";
    }

    public String getAccessControlMode() {
        return this.accessControlMode;
    }

    public Boolean getGuestNetworkAccess() {
        return this.guestNetworkAccess;
    }

    public Boolean getNewDeviceNotify() {
        return this.newDeviceNotify;
    }

    public void setAccessControlMode(String str) {
        this.accessControlMode = str;
    }

    public void setGuestNetworkAccess(Boolean bool) {
        this.guestNetworkAccess = bool;
    }

    public void setNewDeviceNotify(Boolean bool) {
        this.newDeviceNotify = bool;
    }
}
