package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.AppBlockListBean;
import java.util.ArrayList;
import java.util.List;

public class AppBlockResult {
    @SerializedName("all_return")
    private Boolean allReturn;
    private int amount;
    @SerializedName("app_block_list")
    private List<AppBlockListBean> appBlockList = new ArrayList();
    @SerializedName("need_up_to_date")
    private boolean isNeedToUpdate;
    private String version;

    public Boolean getAllReturn() {
        return this.allReturn;
    }

    public int getAmount() {
        return this.amount;
    }

    public List<AppBlockListBean> getAppBlockList() {
        return this.appBlockList;
    }

    public String getVersion() {
        return this.version;
    }

    public boolean isNeedToUpdate() {
        return this.isNeedToUpdate;
    }

    public void merge(AppBlockResult appBlockResult) {
        this.isNeedToUpdate = appBlockResult.isNeedToUpdate;
        this.amount = appBlockResult.amount;
        this.allReturn = appBlockResult.allReturn;
        this.version = appBlockResult.version;
        this.appBlockList = appBlockResult.appBlockList;
    }

    public void setAllReturn(Boolean bool) {
        this.allReturn = bool;
    }

    public void setAmount(int i10) {
        this.amount = i10;
    }

    public void setAppBlockList(List<AppBlockListBean> list) {
        this.appBlockList = list;
    }

    public void setNeedToUpdate(boolean z10) {
        this.isNeedToUpdate = z10;
    }

    public void setVersion(String str) {
        this.version = str;
    }
}
