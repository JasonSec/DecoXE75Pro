package com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo;

import com.google.gson.annotations.SerializedName;

public class HomeCareClockTimeBean {
    @SerializedName("time_begin")
    private Integer begin;
    private Boolean enable;
    @SerializedName("time_end")
    private Integer end;

    public HomeCareClockTimeBean() {
    }

    public HomeCareClockTimeBean(int i10, int i11) {
        this.begin = Integer.valueOf(i10);
        this.end = Integer.valueOf(i11);
    }

    public HomeCareClockTimeBean(boolean z10, int i10, int i11) {
        this.enable = Boolean.valueOf(z10);
        this.begin = Integer.valueOf(i10);
        this.end = Integer.valueOf(i11);
    }

    public Integer getBegin() {
        return this.begin;
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public Integer getEnd() {
        return this.end;
    }

    public void setBegin(Integer num) {
        this.begin = num;
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public void setEnd(Integer num) {
        this.end = num;
    }
}
