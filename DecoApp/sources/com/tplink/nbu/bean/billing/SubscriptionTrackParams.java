package com.tplink.nbu.bean.billing;

public class SubscriptionTrackParams {
    private String accountId;
    private String deviceId;
    private String productId;

    public SubscriptionTrackParams() {
    }

    public SubscriptionTrackParams(String str, String str2, String str3) {
        this.productId = str;
        this.accountId = str2;
        this.deviceId = str3;
    }

    public String getAccountId() {
        return this.accountId;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getProductId() {
        return this.productId;
    }

    public void setAccountId(String str) {
        this.accountId = str;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setProductId(String str) {
        this.productId = str;
    }
}
