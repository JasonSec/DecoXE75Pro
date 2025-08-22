package com.tplink.nbu.bean.billing;

public class PurchaseData {
    private String packageName;
    private String productId;
    private String purchaseToken;

    public PurchaseData() {
    }

    public PurchaseData(String str, String str2, String str3) {
        this.packageName = str;
        this.productId = str2;
        this.purchaseToken = str3;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public String getProductId() {
        return this.productId;
    }

    public String getPurchaseToken() {
        return this.purchaseToken;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public void setProductId(String str) {
        this.productId = str;
    }

    public void setPurchaseToken(String str) {
        this.purchaseToken = str;
    }
}
