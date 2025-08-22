package com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

public class OwnerRemoveInsightsParams {
    @SerializedName("owner_list")
    private List<String> ownerList;

    public OwnerRemoveInsightsParams() {
        this.ownerList = new ArrayList();
    }

    public OwnerRemoveInsightsParams(List<String> list) {
        new ArrayList();
        this.ownerList = list;
    }

    public List<String> getOwnerList() {
        return this.ownerList;
    }

    public void setOwnerList(List<String> list) {
        this.ownerList = list;
    }
}
