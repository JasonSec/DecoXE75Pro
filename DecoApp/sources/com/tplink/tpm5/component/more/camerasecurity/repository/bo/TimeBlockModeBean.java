package com.tplink.tpm5.component.more.camerasecurity.repository.bo;

import com.google.gson.annotations.SerializedName;

public class TimeBlockModeBean {
    private Boolean enable;
    @SerializedName("time_begin")
    private Integer timeBegin;
    @SerializedName("time_end")
    private Integer timeEnd;

    public TimeBlockModeBean() {
    }

    public TimeBlockModeBean(Boolean bool, Integer num, Integer num2) {
        this.enable = bool;
        this.timeBegin = num;
        this.timeEnd = num2;
    }

    public TimeBlockModeBean(Integer num, Integer num2) {
        this.timeBegin = num;
        this.timeEnd = num2;
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public Integer getTimeBegin() {
        return this.timeBegin;
    }

    public Integer getTimeEnd() {
        return this.timeEnd;
    }

    public void merge(TimeBlockModeBean timeBlockModeBean) {
        Boolean bool = timeBlockModeBean.enable;
        if (bool != null) {
            this.enable = bool;
        }
        Integer num = timeBlockModeBean.timeBegin;
        if (num != null) {
            this.timeBegin = num;
        }
        Integer num2 = timeBlockModeBean.timeEnd;
        if (num2 != null) {
            this.timeEnd = num2;
        }
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public void setTimeBegin(Integer num) {
        this.timeBegin = num;
    }

    public void setTimeEnd(Integer num) {
        this.timeEnd = num;
    }
}
