package com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.result;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.typeadapter.DefaultWebsiteTypeAdapter;
import java.util.ArrayList;
import java.util.List;

public class OwnerDefaultWebsiteResult {
    @SerializedName("all_return")
    private Boolean allReturn;
    private int amount;
    @SerializedName("has_app_filter")
    private boolean hasAppFilter = true;
    @SerializedName("need_up_to_date")
    private boolean isNeedToUpdate;
    private int version;
    @SerializedName("website_app_list")
    @JsonAdapter(DefaultWebsiteTypeAdapter.class)
    private List<String> websiteAppList = new ArrayList();

    public Boolean getAllReturn() {
        return this.allReturn;
    }

    public int getAmount() {
        return this.amount;
    }

    public int getVersion() {
        return this.version;
    }

    public List<String> getWebsiteAppList() {
        return this.websiteAppList;
    }

    public boolean isHasAppFilter() {
        return this.hasAppFilter;
    }

    public boolean isNeedToUpdate() {
        return this.isNeedToUpdate;
    }

    public void merge(OwnerDefaultWebsiteResult ownerDefaultWebsiteResult) {
        this.isNeedToUpdate = ownerDefaultWebsiteResult.isNeedToUpdate;
        this.version = ownerDefaultWebsiteResult.version;
        this.websiteAppList = ownerDefaultWebsiteResult.websiteAppList;
        this.hasAppFilter = ownerDefaultWebsiteResult.hasAppFilter;
        this.amount = ownerDefaultWebsiteResult.amount;
        this.allReturn = ownerDefaultWebsiteResult.allReturn;
    }

    public void setAllReturn(Boolean bool) {
        this.allReturn = bool;
    }

    public void setAmount(int i10) {
        this.amount = i10;
    }

    public void setHasAppFilter(boolean z10) {
        this.hasAppFilter = z10;
    }

    public void setNeedToUpdate(boolean z10) {
        this.isNeedToUpdate = z10;
    }

    public void setVersion(int i10) {
        this.version = i10;
    }

    public void setWebsiteAppList(List<String> list) {
        this.websiteAppList = list;
    }
}
