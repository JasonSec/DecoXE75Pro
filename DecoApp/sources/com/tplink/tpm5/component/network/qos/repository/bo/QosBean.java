package com.tplink.tpm5.component.network.qos.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class QosBean implements Serializable, Cloneable {
    @SerializedName("custom_detail")
    private CustomDetailBean customDetail;
    @SerializedName("qos_mode")
    private EnumQosMode qosMode;

    public QosBean() {
    }

    public QosBean(EnumQosMode enumQosMode) {
        this.qosMode = enumQosMode;
    }

    public QosBean clone() {
        try {
            return (QosBean) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public EnumQosCustomLevel getChat() {
        CustomDetailBean customDetailBean = this.customDetail;
        if (customDetailBean != null) {
            return customDetailBean.getChat();
        }
        return null;
    }

    public CustomDetailBean getCustomDetail() {
        return this.customDetail;
    }

    public EnumQosCustomLevel getDownload() {
        CustomDetailBean customDetailBean = this.customDetail;
        if (customDetailBean != null) {
            return customDetailBean.getDownload();
        }
        return null;
    }

    public EnumQosCustomLevel getFileTransfer() {
        CustomDetailBean customDetailBean = this.customDetail;
        if (customDetailBean == null) {
            return null;
        }
        return customDetailBean.getFileTransfer();
    }

    public EnumQosCustomLevel getGame() {
        CustomDetailBean customDetailBean = this.customDetail;
        if (customDetailBean != null) {
            return customDetailBean.getGame();
        }
        return null;
    }

    public EnumQosCustomLevel getMedia() {
        CustomDetailBean customDetailBean = this.customDetail;
        if (customDetailBean != null) {
            return customDetailBean.getMedia();
        }
        return null;
    }

    public EnumQosCustomLevel getOnlineConference() {
        CustomDetailBean customDetailBean = this.customDetail;
        if (customDetailBean == null) {
            return null;
        }
        return customDetailBean.getOnlineConference();
    }

    public EnumQosMode getQosMode() {
        return this.qosMode;
    }

    public EnumQosCustomLevel getSocial() {
        CustomDetailBean customDetailBean = this.customDetail;
        if (customDetailBean == null) {
            return null;
        }
        return customDetailBean.getSocial();
    }

    public EnumQosCustomLevel getStreamingMedia() {
        CustomDetailBean customDetailBean = this.customDetail;
        if (customDetailBean == null) {
            return null;
        }
        return customDetailBean.getStreamingMedia();
    }

    public EnumQosCustomLevel getSurf() {
        CustomDetailBean customDetailBean = this.customDetail;
        if (customDetailBean != null) {
            return customDetailBean.getSurf();
        }
        return null;
    }

    public void setCustomDetail(CustomDetailBean customDetailBean) {
        this.customDetail = customDetailBean;
    }

    public void setQosMode(EnumQosMode enumQosMode) {
        this.qosMode = enumQosMode;
    }
}
