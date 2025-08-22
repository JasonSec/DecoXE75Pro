package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.DpiAppBlockBean;
import java.util.ArrayList;
import java.util.List;

public class DpiAppBlockResult {
    @SerializedName("all_return")
    private Boolean allReturn;
    private int amount;
    @SerializedName("app_block_list")
    private List<DpiAppBlockBean> appBlockList = new ArrayList();
    @SerializedName("need_up_to_date")
    private boolean isNeedToUpdate;
    private int version;

    public Boolean getAllReturn() {
        return this.allReturn;
    }

    public int getAmount() {
        return this.amount;
    }

    public List<DpiAppBlockBean> getAppBlockList() {
        return this.appBlockList;
    }

    public int getVersion() {
        return this.version;
    }

    public boolean isNeedToUpdate() {
        return this.isNeedToUpdate;
    }

    public void merge(DpiAppBlockResult dpiAppBlockResult) {
        this.isNeedToUpdate = dpiAppBlockResult.isNeedToUpdate;
        this.amount = dpiAppBlockResult.amount;
        this.allReturn = dpiAppBlockResult.allReturn;
        this.version = dpiAppBlockResult.version;
        this.appBlockList = dpiAppBlockResult.appBlockList;
    }

    public void setAllReturn(Boolean bool) {
        this.allReturn = bool;
    }

    public void setAmount(int i10) {
        this.amount = i10;
    }

    public void setAppBlockList(List<DpiAppBlockBean> list) {
        this.appBlockList = list;
    }

    public void setNeedToUpdate(boolean z10) {
        this.isNeedToUpdate = z10;
    }

    public void setVersion(int i10) {
        this.version = i10;
    }
}
