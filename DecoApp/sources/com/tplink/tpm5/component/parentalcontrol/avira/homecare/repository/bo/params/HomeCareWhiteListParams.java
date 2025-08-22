package com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class HomeCareWhiteListParams {
    @SerializedName("owner_id")
    private String ownerId;
    private List<String> websites;

    public HomeCareWhiteListParams() {
    }

    public HomeCareWhiteListParams(String str, List<String> list) {
        this.ownerId = str;
        this.websites = list;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public List<String> getWebsites() {
        return this.websites;
    }

    public void setOwnerId(String str) {
        this.ownerId = str;
    }

    public void setWebsites(List<String> list) {
        this.websites = list;
    }
}
