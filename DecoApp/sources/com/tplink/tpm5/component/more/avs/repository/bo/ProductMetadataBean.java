package com.tplink.tpm5.component.more.avs.repository.bo;

import com.google.gson.annotations.SerializedName;

public class ProductMetadataBean {
    @SerializedName("code_challenge")
    private String codeChallenge;
    private String dsn;
    @SerializedName("product_id")
    private String productId;

    public String getCodeChallenge() {
        return this.codeChallenge;
    }

    public String getDsn() {
        return this.dsn;
    }

    public String getProductId() {
        return this.productId;
    }

    public void setCodeChallenge(String str) {
        this.codeChallenge = str;
    }

    public void setDsn(String str) {
        this.dsn = str;
    }

    public void setProductId(String str) {
        this.productId = str;
    }
}
