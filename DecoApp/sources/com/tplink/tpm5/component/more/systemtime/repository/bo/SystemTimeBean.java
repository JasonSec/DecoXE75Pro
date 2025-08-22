package com.tplink.tpm5.component.more.systemtime.repository.bo;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

public class SystemTimeBean {
    private static final String EUROPE_KIEV_REGION = "Europe/Kiev";
    private static final String EUROPE_KYIV_REGION = "Europe/Kyiv";
    @SerializedName("tz_region")
    @JsonAdapter(SystemRegionAdapter.class)
    private String region;
    @SerializedName("time")
    private Long time;
    @SerializedName("timezone")
    private Integer timezone;

    public String getRealRegion() {
        return EUROPE_KYIV_REGION.equals(this.region) ? EUROPE_KIEV_REGION : this.region;
    }

    public String getRegion() {
        return this.region;
    }

    public Long getTime() {
        return this.time;
    }

    public Integer getTimezone() {
        return this.timezone;
    }

    public void setRegion(String str) {
        this.region = str;
    }

    public void setTime(Long l10) {
        this.time = l10;
    }

    public void setTimezone(Integer num) {
        this.timezone = num;
    }
}
