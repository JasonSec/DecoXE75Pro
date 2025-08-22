package com.tplink.tpm5.component.network.client.repository.bo;

import androidx.annotation.Nullable;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;

public class LinkPriorityBean implements Serializable, Cloneable {
    private List<EnumConnectionType> band;
    @SerializedName("band_auto")
    private boolean bandAuto = true;
    @SerializedName("device_auto")
    private boolean deviceAuto = true;
    @SerializedName("device_id")
    private String deviceId;

    public LinkPriorityBean clone() {
        LinkPriorityBean linkPriorityBean;
        CloneNotSupportedException e10;
        try {
            linkPriorityBean = (LinkPriorityBean) super.clone();
            try {
                if (this.band != null) {
                    linkPriorityBean.setBand(new ArrayList(this.band));
                }
            } catch (CloneNotSupportedException e11) {
                e10 = e11;
                e10.printStackTrace();
                return linkPriorityBean;
            }
        } catch (CloneNotSupportedException e12) {
            CloneNotSupportedException cloneNotSupportedException = e12;
            linkPriorityBean = null;
            e10 = cloneNotSupportedException;
            e10.printStackTrace();
            return linkPriorityBean;
        }
        return linkPriorityBean;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && obj.getClass() == getClass()) {
            LinkPriorityBean linkPriorityBean = (LinkPriorityBean) obj;
            if (!Objects.equals(Boolean.valueOf(this.bandAuto), Boolean.valueOf(linkPriorityBean.bandAuto)) || !Objects.equals(Boolean.valueOf(this.deviceAuto), Boolean.valueOf(linkPriorityBean.deviceAuto)) || !Objects.equals(this.deviceId, linkPriorityBean.deviceId)) {
                return false;
            }
            List<EnumConnectionType> list = this.band;
            if (list == null && linkPriorityBean.band == null) {
                return true;
            }
            if (!(list == null || linkPriorityBean.band == null || list.size() != linkPriorityBean.band.size())) {
                HashSet hashSet = new HashSet(this.band);
                HashSet hashSet2 = new HashSet(linkPriorityBean.band);
                return hashSet.size() == hashSet2.size() && hashSet.containsAll(hashSet2);
            }
        }
        return false;
    }

    public List<EnumConnectionType> getBand() {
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

    public void setBand(List<EnumConnectionType> list) {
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
