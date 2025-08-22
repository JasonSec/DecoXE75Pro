package com.tplink.tpm5.component.more.trafficusage.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.trafficusage.repository.bo.TrafficUsagePeriodMode;

public class TrafficUsageInfoParam {
    private int amount;
    @SerializedName("client_mac")
    private String clientMac;
    @SerializedName("end_date")
    private Long endDate;
    @SerializedName("period_mode")
    @TrafficUsagePeriodMode
    private String periodMode;
    @SerializedName("start_date")
    private Long startDate;
    @SerializedName("start_index")
    private int startIndex;

    public TrafficUsageInfoParam() {
    }

    public TrafficUsageInfoParam(String str, Long l10, Long l11, int i10, int i11) {
        this.periodMode = str;
        this.startDate = l10;
        this.endDate = l11;
        this.startIndex = i10;
        this.amount = i11;
    }

    public TrafficUsageInfoParam(String str, String str2, Long l10, Long l11, int i10, int i11) {
        this.periodMode = str;
        this.clientMac = str2;
        this.startDate = l10;
        this.endDate = l11;
        this.startIndex = i10;
        this.amount = i11;
    }

    public int getAmount() {
        return this.amount;
    }

    public String getClientMac() {
        return this.clientMac;
    }

    public Long getEndDate() {
        return this.endDate;
    }

    public String getPeriodMode() {
        return this.periodMode;
    }

    public Long getStartDate() {
        return this.startDate;
    }

    public int getStartIndex() {
        return this.startIndex;
    }

    public void setAmount(int i10) {
        this.amount = i10;
    }

    public void setClientMac(String str) {
        this.clientMac = str;
    }

    public void setEndDate(Long l10) {
        this.endDate = l10;
    }

    public void setPeriodMode(String str) {
        this.periodMode = str;
    }

    public void setStartDate(Long l10) {
        this.startDate = l10;
    }

    public void setStartIndex(int i10) {
        this.startIndex = i10;
    }
}
