package com.tplink.nbu.bean.billing;

import com.google.gson.annotations.SerializedName;

public class ProductBean {
    private String combinedProduct;
    private int networks;
    private String productGroup;
    private int productType;
    @SerializedName("id")
    private String sku;
    private String subscriptionGroup;

    public String getCombinedProduct() {
        return this.combinedProduct;
    }

    public int getNetworks() {
        return this.networks;
    }

    public String getProductGroup() {
        return this.productGroup;
    }

    public int getProductType() {
        return this.productType;
    }

    public String getSku() {
        return this.sku;
    }

    public String getSubscriptionGroup() {
        return this.subscriptionGroup;
    }

    public void setCombinedProduct(String str) {
        this.combinedProduct = str;
    }

    public void setNetworks(int i10) {
        this.networks = i10;
    }

    public void setProductGroup(String str) {
        this.productGroup = str;
    }

    public void setProductType(int i10) {
        this.productType = i10;
    }

    public void setSku(String str) {
        this.sku = str;
    }

    public void setSubscriptionGroup(String str) {
        this.subscriptionGroup = str;
    }
}
