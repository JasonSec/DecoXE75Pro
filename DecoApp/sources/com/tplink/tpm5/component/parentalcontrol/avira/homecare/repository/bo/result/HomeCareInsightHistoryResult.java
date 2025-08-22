package com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareWebsiteViewMoment;
import java.util.List;

public class HomeCareInsightHistoryResult {
    private List<HomeCareWebsiteViewMoment> history;
    @SerializedName("owner_id")
    private String ownerId;

    public List<HomeCareWebsiteViewMoment> getHistory() {
        return this.history;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public void setHistory(List<HomeCareWebsiteViewMoment> list) {
        this.history = list;
    }

    public void setOwnerId(String str) {
        this.ownerId = str;
    }
}
