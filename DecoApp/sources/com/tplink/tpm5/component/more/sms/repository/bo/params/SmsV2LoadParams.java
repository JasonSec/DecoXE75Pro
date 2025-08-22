package com.tplink.tpm5.component.more.sms.repository.bo.params;

import com.google.gson.annotations.SerializedName;

public class SmsV2LoadParams {
    private int amount = 8;
    @SerializedName("from_id")
    private Integer fromId;
    @SerializedName("phone_num")
    private String phoneNum;
    @SerializedName("start_id")
    private Integer startId;

    public SmsV2LoadParams() {
    }

    public SmsV2LoadParams(String str, Integer num, Integer num2) {
        this.phoneNum = str;
        this.startId = num;
        this.fromId = num2;
    }

    public int getAmount() {
        return this.amount;
    }

    public Integer getFromId() {
        return this.fromId;
    }

    public String getPhoneNum() {
        return this.phoneNum;
    }

    public Integer getStartId() {
        return this.startId;
    }

    public void setAmount(int i10) {
        this.amount = i10;
    }

    public void setFromId(Integer num) {
        this.fromId = num;
    }

    public void setPhoneNum(String str) {
        this.phoneNum = str;
    }

    public void setStartId(Integer num) {
        this.startId = num;
    }
}
