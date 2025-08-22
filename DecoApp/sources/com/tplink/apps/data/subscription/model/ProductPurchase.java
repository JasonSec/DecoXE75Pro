package com.tplink.apps.data.subscription.model;

public class ProductPurchase {
    private String deviceId;
    private String productGroup;
    private String productID;
    private int productType;
    private String purchasedProductId;

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getProductGroup() {
        return this.productGroup;
    }

    public String getProductID() {
        return this.productID;
    }

    public int getProductType() {
        return this.productType;
    }

    public String getPurchasedProductId() {
        return this.purchasedProductId;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setProductGroup(String str) {
        this.productGroup = str;
    }

    public void setProductID(String str) {
        this.productID = str;
    }

    public void setProductType(int i10) {
        this.productType = i10;
    }

    public void setPurchasedProductId(String str) {
        this.purchasedProductId = str;
    }
}
