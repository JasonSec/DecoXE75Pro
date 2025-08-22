package com.tplink.tpm5.component.account.subscription.repository.bo;

import com.google.gson.annotations.SerializedName;

public class HomeCareServiceStateParams {
    @SerializedName("features")
    private AviraServiceFeatures aviraFeatures;
    @SerializedName("avira_service_status")
    private String aviraServiceStatus;

    public HomeCareServiceStateParams() {
    }

    public HomeCareServiceStateParams(String str) {
        this.aviraServiceStatus = str;
    }

    public AviraServiceFeatures getAviraFeatures() {
        return this.aviraFeatures;
    }

    public String getAviraServiceStatus() {
        return this.aviraServiceStatus;
    }

    public void setAviraFeatures(AviraServiceFeatures aviraServiceFeatures) {
        this.aviraFeatures = aviraServiceFeatures;
    }

    public void setAviraServiceStatus(String str) {
        this.aviraServiceStatus = str;
    }
}
