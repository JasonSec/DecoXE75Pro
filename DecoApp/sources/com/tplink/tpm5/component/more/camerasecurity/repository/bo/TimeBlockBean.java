package com.tplink.tpm5.component.more.camerasecurity.repository.bo;

import com.google.gson.annotations.SerializedName;

public class TimeBlockBean {
    public static final int DEFAULT_TIME_END = 450;
    public static final int DEFAULT_TIME_START = 1200;
    @SerializedName("custom_workday")
    private Byte customWorkday;
    private TimeBlockModeBean daily;
    private Boolean enable;
    private String mode;
    private TimeBlockModeBean weekend;
    private TimeBlockModeBean workday;

    public TimeBlockBean() {
    }

    public TimeBlockBean(String str, Boolean bool, TimeBlockModeBean timeBlockModeBean, TimeBlockModeBean timeBlockModeBean2, TimeBlockModeBean timeBlockModeBean3) {
        this.mode = str;
        this.enable = bool;
        this.daily = timeBlockModeBean;
        this.workday = timeBlockModeBean2;
        this.weekend = timeBlockModeBean3;
    }

    public Byte getCustomWorkday() {
        return this.customWorkday;
    }

    public TimeBlockModeBean getDaily() {
        return this.daily;
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public String getMode() {
        return this.mode;
    }

    public TimeBlockModeBean getWeekend() {
        return this.weekend;
    }

    public TimeBlockModeBean getWorkday() {
        return this.workday;
    }

    public void merge(TimeBlockBean timeBlockBean) {
        if (timeBlockBean.getEnable() != null) {
            this.enable = timeBlockBean.enable;
        }
        if (timeBlockBean.getMode() != null) {
            this.mode = timeBlockBean.mode;
        }
        if (timeBlockBean.getCustomWorkday() != null) {
            this.customWorkday = timeBlockBean.customWorkday;
        }
        if (this.daily == null) {
            this.daily = new TimeBlockModeBean(1200, 450);
        }
        if (timeBlockBean.getDaily() != null) {
            this.daily.merge(timeBlockBean.getDaily());
        }
        if (this.workday == null) {
            this.workday = new TimeBlockModeBean(1200, 450);
        }
        if (timeBlockBean.getWorkday() != null) {
            this.workday.merge(timeBlockBean.getWorkday());
        }
        if (this.weekend == null) {
            this.weekend = new TimeBlockModeBean(1200, 450);
        }
        if (timeBlockBean.getWeekend() != null) {
            this.weekend.merge(timeBlockBean.getWeekend());
        }
    }

    public void setCustomWorkday(Byte b10) {
        this.customWorkday = b10;
    }

    public void setDaily(TimeBlockModeBean timeBlockModeBean) {
        this.daily = timeBlockModeBean;
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public void setMode(String str) {
        this.mode = str;
    }

    public void setWeekend(TimeBlockModeBean timeBlockModeBean) {
        this.weekend = timeBlockModeBean;
    }

    public void setWorkday(TimeBlockModeBean timeBlockModeBean) {
        this.workday = timeBlockModeBean;
    }
}
