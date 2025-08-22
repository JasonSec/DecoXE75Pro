package com.tplink.nbu.bean.homecare;

import java.io.Serializable;

public class PurchaseQualificationBean implements Serializable {
    private boolean hasQualification;
    private String provider;

    public String getProvider() {
        return this.provider;
    }

    public boolean isHasQualification() {
        return this.hasQualification;
    }

    public void setHasQualification(boolean z10) {
        this.hasQualification = z10;
    }

    public void setProvider(String str) {
        this.provider = str;
    }
}
