package com.tplink.tpm5.component.network.client.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class SpeedLimitBean implements Serializable, Cloneable {
    @SerializedName("is_custom")
    private boolean isCustom;
    private int speed;

    public SpeedLimitBean() {
    }

    public SpeedLimitBean(int i10, boolean z10) {
        this.speed = i10;
        this.isCustom = z10;
    }

    public SpeedLimitBean clone() {
        try {
            return (SpeedLimitBean) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public int getSpeed() {
        return this.speed;
    }

    public boolean isCustom() {
        return this.isCustom;
    }

    public void setCustom(boolean z10) {
        this.isCustom = z10;
    }

    public void setSpeed(int i10) {
        this.speed = i10;
    }
}
