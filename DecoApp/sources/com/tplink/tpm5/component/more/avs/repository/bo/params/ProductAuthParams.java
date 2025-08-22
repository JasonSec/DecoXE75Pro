package com.tplink.tpm5.component.more.avs.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.avs.repository.bo.ProductAuthBean;

public class ProductAuthParams {
    private ProductAuthBean authorization;
    @SerializedName("auto_voice")
    private boolean autoVoice;

    public ProductAuthParams() {
    }

    public ProductAuthParams(String str, String str2, String str3, String str4, String str5, boolean z10) {
        this.authorization = new ProductAuthBean(str, str2, str3, str4, str5);
        this.autoVoice = z10;
    }

    public ProductAuthBean getAuthorization() {
        return this.authorization;
    }

    public boolean isAutoVoice() {
        return this.autoVoice;
    }

    public void setAuthorization(ProductAuthBean productAuthBean) {
        this.authorization = productAuthBean;
    }

    public void setAutoVoice(boolean z10) {
        this.autoVoice = z10;
    }
}
