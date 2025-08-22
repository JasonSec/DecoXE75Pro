package com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class HomeCareInsightHistoryRemoveParams {
    @SerializedName("owner_list")
    private List<String> ownerList;

    public HomeCareInsightHistoryRemoveParams(List<String> list) {
        this.ownerList = list;
    }

    public List<String> getOwnerList() {
        return this.ownerList;
    }

    public void setOwnerList(List<String> list) {
        this.ownerList = list;
    }
}
