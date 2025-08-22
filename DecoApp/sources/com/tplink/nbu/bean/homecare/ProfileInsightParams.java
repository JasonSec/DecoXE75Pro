package com.tplink.nbu.bean.homecare;

import com.tplink.nbu.define.PeriodType;
import java.io.Serializable;
import java.util.List;

public class ProfileInsightParams implements Serializable {
    private Integer appId;
    @Deprecated
    private String category;
    private Integer categoryId;
    private String date;
    private String deviceId;
    private String endDate;
    private DpiPeriodParams period;
    private String profileId;
    private List<String> profileIdList;
    private String startDate;
    private String terminalId;

    public static class DpiPeriodParams implements Serializable {
        private String endDate;
        @PeriodType
        private String periodType;
        private String startDate;

        public String getEndDate() {
            return this.endDate;
        }

        public String getPeriodType() {
            return this.periodType;
        }

        public String getStartDate() {
            return this.startDate;
        }

        public void setEndDate(String str) {
            this.endDate = str;
        }

        public void setPeriodType(String str) {
            this.periodType = str;
        }

        public void setStartDate(String str) {
            this.startDate = str;
        }
    }

    public ProfileInsightParams() {
    }

    public ProfileInsightParams(String str, String str2) {
        this.deviceId = str;
        this.date = str2;
    }

    public ProfileInsightParams(String str, String str2, DpiPeriodParams dpiPeriodParams) {
        this.deviceId = str;
        this.profileId = str2;
        this.period = dpiPeriodParams;
    }

    public ProfileInsightParams(String str, String str2, String str3) {
        this.deviceId = str;
        this.profileId = str2;
        this.date = str3;
    }

    public ProfileInsightParams(String str, String str2, String str3, String str4) {
        this.deviceId = str;
        this.profileId = str2;
        this.startDate = str3;
        this.endDate = str4;
    }

    public Integer getAppId() {
        return this.appId;
    }

    @Deprecated
    public String getCategory() {
        return this.category;
    }

    public Integer getCategoryId() {
        return this.categoryId;
    }

    public String getDate() {
        return this.date;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getEndDate() {
        return this.endDate;
    }

    public DpiPeriodParams getPeriod() {
        return this.period;
    }

    public String getProfileId() {
        return this.profileId;
    }

    public List<String> getProfileIdList() {
        return this.profileIdList;
    }

    public String getStartDate() {
        return this.startDate;
    }

    public String getTerminalId() {
        return this.terminalId;
    }

    public void setAppId(Integer num) {
        this.appId = num;
    }

    @Deprecated
    public void setCategory(String str) {
        this.category = str;
    }

    public void setCategoryId(Integer num) {
        this.categoryId = num;
    }

    public void setDate(String str) {
        this.date = str;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setEndDate(String str) {
        this.endDate = str;
    }

    public void setPeriod(DpiPeriodParams dpiPeriodParams) {
        this.period = dpiPeriodParams;
    }

    public void setProfileId(String str) {
        this.profileId = str;
    }

    public void setProfileIdList(List<String> list) {
        this.profileIdList = list;
    }

    public void setStartDate(String str) {
        this.startDate = str;
    }

    public void setTerminalId(String str) {
        this.terminalId = str;
    }
}
