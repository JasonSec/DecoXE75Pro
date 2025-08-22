package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

public class FamilyTimeBean implements Serializable {
    @SerializedName("client_list")
    private List<String> clientList;
    private Boolean enable;
    @SerializedName("end_timestamp")
    private Long endTimestamp;
    @SerializedName("remaining_time")
    private Integer remainingTime;
    private Integer time;

    public FamilyTimeBean() {
    }

    public FamilyTimeBean(List<String> list) {
        this.clientList = list;
    }

    public FamilyTimeBean(boolean z10) {
        this.enable = Boolean.valueOf(z10);
    }

    public FamilyTimeBean(boolean z10, int i10) {
        this.enable = Boolean.valueOf(z10);
        this.time = Integer.valueOf(i10);
    }

    public List<String> getClientList() {
        return this.clientList;
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public Long getEndTimestamp() {
        return this.endTimestamp;
    }

    public Integer getRemainingTime() {
        return this.remainingTime;
    }

    public int getRemainingTimeValue() {
        Integer num = this.remainingTime;
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public Integer getTime() {
        return this.time;
    }

    public boolean isEnable() {
        Boolean bool = this.enable;
        return bool != null && bool.booleanValue();
    }

    public void setClientList(List<String> list) {
        this.clientList = list;
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public void setEndTimestamp(Long l10) {
        this.endTimestamp = l10;
    }

    public void setRemainingTime(Integer num) {
        this.remainingTime = num;
    }

    public void setTime(Integer num) {
        this.time = num;
    }
}
