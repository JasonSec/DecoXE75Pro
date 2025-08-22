package com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.WebsiteViewMoment;
import java.util.ArrayList;
import java.util.List;

public class OwnerObtainInsightHistoryResult {
    @SerializedName("history")
    private List<WebsiteViewMoment> historyList = new ArrayList();
    @SerializedName("owner_id")
    private String ownerId;

    public List<WebsiteViewMoment> getHistoryList() {
        return this.historyList;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public void setHistoryList(List<WebsiteViewMoment> list) {
        this.historyList = list;
    }

    public void setOwnerId(String str) {
        this.ownerId = str;
    }
}
