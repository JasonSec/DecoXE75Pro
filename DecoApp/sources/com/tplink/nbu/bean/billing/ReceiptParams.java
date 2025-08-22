package com.tplink.nbu.bean.billing;

public class ReceiptParams {
    private String accountId;
    private String appName;
    private String platform;
    private PurchaseData purchaseData;

    public ReceiptParams() {
        this.platform = "Android";
    }

    public ReceiptParams(String str, PurchaseData purchaseData2) {
        this.platform = "Android";
        this.accountId = str;
        this.purchaseData = purchaseData2;
    }

    public ReceiptParams(String str, String str2, PurchaseData purchaseData2) {
        this.platform = str;
        this.accountId = str2;
        this.purchaseData = purchaseData2;
    }

    public ReceiptParams(String str, String str2, String str3, PurchaseData purchaseData2) {
        this.platform = str;
        this.appName = str2;
        this.accountId = str3;
        this.purchaseData = purchaseData2;
    }

    public String getAccountId() {
        return this.accountId;
    }

    public String getAppName() {
        return this.appName;
    }

    public String getPlatform() {
        return this.platform;
    }

    public PurchaseData getPurchaseData() {
        return this.purchaseData;
    }

    public void setAccountId(String str) {
        this.accountId = str;
    }

    public void setAppName(String str) {
        this.appName = str;
    }

    public void setPlatform(String str) {
        this.platform = str;
    }

    public void setPurchaseData(PurchaseData purchaseData2) {
        this.purchaseData = purchaseData2;
    }
}
