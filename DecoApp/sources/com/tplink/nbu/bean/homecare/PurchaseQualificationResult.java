package com.tplink.nbu.bean.homecare;

import java.io.Serializable;
import java.util.List;

public class PurchaseQualificationResult implements Serializable {
    private List<PurchaseQualificationBean> providerQualifications;

    public List<PurchaseQualificationBean> getProviderQualifications() {
        return this.providerQualifications;
    }

    public void setProviderQualifications(List<PurchaseQualificationBean> list) {
        this.providerQualifications = list;
    }
}
