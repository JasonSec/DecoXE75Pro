package com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.InsightBean;
import java.util.ArrayList;
import java.util.List;

public class OwnerObtainInsightResult {
    @SerializedName("insights")
    private List<InsightBean> insightBeans = new ArrayList();
    @SerializedName("owner_id")
    private String ownerId;

    public List<InsightBean> getInsightBeans() {
        return this.insightBeans;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public void setInsightBeans(List<InsightBean> list) {
        this.insightBeans = list;
    }

    public void setOwnerId(String str) {
        this.ownerId = str;
    }
}
