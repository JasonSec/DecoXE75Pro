package com.tplink.tpm5.component.network.message.repository.bo.content;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class InternetHistoryBeanV2 implements Serializable {
    @SerializedName("most_visited_app_or_website")
    private List<WebsiteSpendBeanV2> mostVisitedAppWebsiteList = new ArrayList();
    @SerializedName("owner_id")
    private String ownerId;
    @SerializedName("owner_name")
    @JsonAdapter(Base64TypeAdapter.class)
    private String ownerName;

    public List<WebsiteSpendBeanV2> getMostVisitedAppWebsiteList() {
        return this.mostVisitedAppWebsiteList;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public String getOwnerName() {
        return this.ownerName;
    }

    public void setMostVisitedAppWebsiteList(List<WebsiteSpendBeanV2> list) {
        this.mostVisitedAppWebsiteList = list;
    }

    public void setOwnerId(String str) {
        this.ownerId = str;
    }

    public void setOwnerName(String str) {
        this.ownerName = str;
    }
}
