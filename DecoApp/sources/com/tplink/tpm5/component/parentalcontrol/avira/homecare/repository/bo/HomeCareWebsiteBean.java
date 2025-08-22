package com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo;

import com.google.gson.annotations.SerializedName;

public class HomeCareWebsiteBean {
    private int count;
    @SerializedName("spend_time")
    private int spendTime;
    private String url;

    public int getCount() {
        return this.count;
    }

    public int getSpendTime() {
        return this.spendTime;
    }

    public String getUrl() {
        return this.url;
    }

    public void setCount(int i10) {
        this.count = i10;
    }

    public void setSpendTime(int i10) {
        this.spendTime = i10;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}
