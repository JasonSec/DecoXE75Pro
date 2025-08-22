package com.tplink.nbu.bean.traffic;

public class TrafficUsagePeriodParams {
    private String endDate;
    private String periodType;
    private String startDate;

    public TrafficUsagePeriodParams() {
    }

    public TrafficUsagePeriodParams(String str, String str2, String str3) {
        this.periodType = str;
        this.startDate = str2;
        this.endDate = str3;
    }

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
