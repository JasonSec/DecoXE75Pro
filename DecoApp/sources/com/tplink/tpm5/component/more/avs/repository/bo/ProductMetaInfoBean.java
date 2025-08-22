package com.tplink.tpm5.component.more.avs.repository.bo;

import com.google.gson.annotations.SerializedName;

public class ProductMetaInfoBean {
    @SerializedName("device_id")
    private String deviceId;
    @SerializedName("product_metadata")
    private ProductMetadataBean productMetadata;

    public String getDeviceId() {
        return this.deviceId;
    }

    public ProductMetadataBean getProductMetadata() {
        return this.productMetadata;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setProductMetadata(ProductMetadataBean productMetadataBean) {
        this.productMetadata = productMetadataBean;
    }
}
