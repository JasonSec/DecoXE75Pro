package com.tplink.apps.data.iot.client.model.network;

import androidx.annotation.Nullable;
import com.google.gson.annotations.SerializedName;
import com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

public class SimpleLinkPriorityBean implements Serializable, Cloneable {
    private List<EnumIoTClientConnectionType> band;
    @SerializedName("band_auto")
    private boolean bandAuto = true;
    @SerializedName("device_auto")
    private boolean deviceAuto = true;
    @SerializedName("device_id")
    private String deviceId;

    public SimpleLinkPriorityBean clone() {
        SimpleLinkPriorityBean simpleLinkPriorityBean;
        CloneNotSupportedException e10;
        try {
            simpleLinkPriorityBean = (SimpleLinkPriorityBean) super.clone();
            try {
                List<EnumIoTClientConnectionType> list = this.band;
                if (list != null) {
                    simpleLinkPriorityBean.setBand(list);
                }
                simpleLinkPriorityBean.deviceId = this.deviceId;
                simpleLinkPriorityBean.bandAuto = this.bandAuto;
                simpleLinkPriorityBean.deviceAuto = this.deviceAuto;
            } catch (CloneNotSupportedException e11) {
                e10 = e11;
                e10.printStackTrace();
                return simpleLinkPriorityBean;
            }
        } catch (CloneNotSupportedException e12) {
            CloneNotSupportedException cloneNotSupportedException = e12;
            simpleLinkPriorityBean = null;
            e10 = cloneNotSupportedException;
            e10.printStackTrace();
            return simpleLinkPriorityBean;
        }
        return simpleLinkPriorityBean;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && obj.getClass() == getClass()) {
            SimpleLinkPriorityBean simpleLinkPriorityBean = (SimpleLinkPriorityBean) obj;
            if (Objects.equals(Boolean.valueOf(this.bandAuto), Boolean.valueOf(simpleLinkPriorityBean.bandAuto)) && Objects.equals(Boolean.valueOf(this.deviceAuto), Boolean.valueOf(simpleLinkPriorityBean.deviceAuto)) && Objects.equals(this.deviceId, simpleLinkPriorityBean.deviceId) && !Objects.equals(this.band, simpleLinkPriorityBean.band)) {
                return true;
            }
        }
        return false;
    }

    public List<EnumIoTClientConnectionType> getBand() {
        return this.band;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Boolean.valueOf(this.bandAuto), this.band, Boolean.valueOf(this.deviceAuto), this.deviceId});
    }

    public boolean isBandAuto() {
        return this.bandAuto;
    }

    public boolean isDeviceAuto() {
        return this.deviceAuto;
    }

    public void setBand(List<EnumIoTClientConnectionType> list) {
        this.band = list;
    }

    public void setBandAuto(boolean z10) {
        this.bandAuto = z10;
    }

    public void setDeviceAuto(boolean z10) {
        this.deviceAuto = z10;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }
}
