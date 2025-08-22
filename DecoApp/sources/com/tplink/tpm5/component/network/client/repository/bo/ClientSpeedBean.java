package com.tplink.tpm5.component.network.client.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class ClientSpeedBean implements Serializable, Cloneable {
    @SerializedName("down_speed")
    private int downSpeed;
    @SerializedName("in_hnat")
    private boolean inHnat;
    private String mac;
    @SerializedName("up_speed")
    private int upSpeed;

    public ClientSpeedBean clone() {
        try {
            return (ClientSpeedBean) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public int getDownSpeed() {
        return this.downSpeed;
    }

    public Boolean getInHnat() {
        return Boolean.valueOf(this.inHnat);
    }

    public String getMac() {
        return this.mac;
    }

    public int getUpSpeed() {
        return this.upSpeed;
    }

    public void setDownSpeed(int i10) {
        this.downSpeed = i10;
    }

    public void setInHnat(boolean z10) {
        this.inHnat = z10;
    }

    public void setMac(String str) {
        this.mac = str;
    }

    public void setUpSpeed(int i10) {
        this.upSpeed = i10;
    }
}
