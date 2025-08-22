package com.tplink.tpm5.component.quicksetup.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class QsDateTimeBean implements Serializable {
    private long time;
    private int timezone;
    @SerializedName("tz_region")
    private String tzRegion;

    public QsDateTimeBean() {
    }

    public QsDateTimeBean(long j10, int i10, String str) {
        this.time = j10;
        this.timezone = i10;
        this.tzRegion = str;
    }

    public long getTime() {
        return this.time;
    }

    public int getTimezone() {
        return this.timezone;
    }

    public String getTzRegion() {
        return this.tzRegion;
    }

    public void setTime(long j10) {
        this.time = j10;
    }

    public void setTimezone(int i10) {
        this.timezone = i10;
    }

    public void setTzRegion(String str) {
        this.tzRegion = str;
    }
}
