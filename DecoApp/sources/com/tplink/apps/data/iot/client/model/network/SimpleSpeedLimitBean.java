package com.tplink.apps.data.iot.client.model.network;

import androidx.annotation.Nullable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Objects;

public class SimpleSpeedLimitBean implements Serializable, Cloneable {
    @SerializedName("down_speed")
    private int downSpeed;
    private boolean enable;
    @SerializedName("up_speed")
    private int upSpeed;

    public SimpleSpeedLimitBean() {
    }

    public SimpleSpeedLimitBean(boolean z10, int i10, int i11) {
        this.enable = z10;
        this.upSpeed = i10;
        this.downSpeed = i11;
    }

    public SimpleSpeedLimitBean clone() {
        try {
            return (SimpleSpeedLimitBean) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        SimpleSpeedLimitBean simpleSpeedLimitBean = (SimpleSpeedLimitBean) obj;
        return Objects.equals(Boolean.valueOf(this.enable), Boolean.valueOf(simpleSpeedLimitBean.enable)) && Objects.equals(Integer.valueOf(this.upSpeed), Integer.valueOf(simpleSpeedLimitBean.upSpeed)) && Objects.equals(Integer.valueOf(this.downSpeed), Integer.valueOf(simpleSpeedLimitBean.downSpeed));
    }

    public int getDownSpeed() {
        return this.downSpeed;
    }

    public int getUpSpeed() {
        return this.upSpeed;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Boolean.valueOf(this.enable), Integer.valueOf(this.upSpeed), Integer.valueOf(this.downSpeed)});
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setDownSpeed(int i10) {
        this.downSpeed = i10;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setUpSpeed(int i10) {
        this.upSpeed = i10;
    }
}
