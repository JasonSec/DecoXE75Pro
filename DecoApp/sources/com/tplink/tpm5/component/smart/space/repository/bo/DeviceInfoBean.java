package com.tplink.tpm5.component.smart.space.repository.bo;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class DeviceInfoBean implements Serializable, Cloneable {
    private String mac;
    @SerializedName("space_id")
    @Expose(deserialize = false)
    private String spaceId;

    public DeviceInfoBean clone() {
        try {
            return (DeviceInfoBean) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public String getMac() {
        return this.mac;
    }

    public String getSpaceId() {
        return this.spaceId;
    }

    public void setMac(String str) {
        this.mac = str;
    }

    public void setSpaceId(String str) {
        this.spaceId = str;
    }
}
