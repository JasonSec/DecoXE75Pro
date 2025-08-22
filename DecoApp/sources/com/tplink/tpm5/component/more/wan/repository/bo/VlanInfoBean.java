package com.tplink.tpm5.component.more.wan.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class VlanInfoBean implements Serializable {
    private static final long serialVersionUID = 9207169420035869813L;
    private boolean enable;
    @SerializedName("tag_802_1q")
    private Boolean enableQTag;
    private Integer priority;
    @SerializedName("support_tag_802_1q")
    private Boolean supportQTag;
    @SerializedName("vlan_id")
    private Integer vlanId;

    public VlanInfoBean() {
    }

    public VlanInfoBean(boolean z10, Integer num, Integer num2, Boolean bool, Boolean bool2) {
        this.enable = z10;
        this.vlanId = num;
        this.priority = num2;
        this.enableQTag = bool;
        this.supportQTag = bool2;
    }

    public Boolean getEnableQTag() {
        return this.enableQTag;
    }

    public Integer getPriority() {
        return this.priority;
    }

    public Boolean getSupportQTag() {
        return this.supportQTag;
    }

    public Integer getVlanId() {
        return this.vlanId;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setEnableQTag(Boolean bool) {
        this.enableQTag = bool;
    }

    public void setPriority(Integer num) {
        this.priority = num;
    }

    public void setSupportQTag(Boolean bool) {
        this.supportQTag = bool;
    }

    public void setVlanId(Integer num) {
        this.vlanId = num;
    }
}
