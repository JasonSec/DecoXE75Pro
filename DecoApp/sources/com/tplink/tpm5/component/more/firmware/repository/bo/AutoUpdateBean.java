package com.tplink.tpm5.component.more.firmware.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import rd.b;

public class AutoUpdateBean implements Serializable {
    @SerializedName("enable_auto_update")
    private Boolean enableAutoUpdate;
    @SerializedName("time_begin")
    private Integer timeBegin;
    @SerializedName("time_end")
    private Integer timeEnd;

    public AutoUpdateBean() {
    }

    public AutoUpdateBean(Boolean bool, Integer num, Integer num2) {
        this.enableAutoUpdate = bool;
        this.timeBegin = num;
        this.timeEnd = num2;
    }

    public AutoUpdateBean(Integer num, Integer num2) {
        this.timeBegin = num;
        this.timeEnd = num2;
    }

    public Boolean getEnableAutoUpdate() {
        return this.enableAutoUpdate;
    }

    public Integer getTimeBegin() {
        return this.timeBegin;
    }

    public Integer getTimeEnd() {
        return this.timeEnd;
    }

    public void setEnableAutoUpdate(Boolean bool) {
        this.enableAutoUpdate = bool;
    }

    public void setTimeBegin(Integer num) {
        this.timeBegin = num;
    }

    public void setTimeEnd(Integer num) {
        this.timeEnd = num;
    }

    public String toString() {
        return b.a().z(this);
    }
}
