package com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareAppBlockBean;
import java.util.ArrayList;
import java.util.List;

public class HomeCareAppBlockResult {
    @SerializedName("all_return")
    private Boolean allReturn;
    private int amount;
    @SerializedName("app_block_list")
    private List<HomeCareAppBlockBean> appBlockList = new ArrayList();
    @SerializedName("need_up_to_date")
    private boolean isNeedToUpdate;
    private int version;

    public Boolean getAllReturn() {
        return this.allReturn;
    }

    public int getAmount() {
        return this.amount;
    }

    public List<HomeCareAppBlockBean> getAppBlockList() {
        return this.appBlockList;
    }

    public int getVersion() {
        return this.version;
    }

    public boolean isNeedToUpdate() {
        return this.isNeedToUpdate;
    }

    public void merge(HomeCareAppBlockResult homeCareAppBlockResult) {
        this.isNeedToUpdate = homeCareAppBlockResult.isNeedToUpdate;
        this.amount = homeCareAppBlockResult.amount;
        this.allReturn = homeCareAppBlockResult.allReturn;
        this.version = homeCareAppBlockResult.version;
        this.appBlockList = homeCareAppBlockResult.appBlockList;
    }

    public void setAllReturn(Boolean bool) {
        this.allReturn = bool;
    }

    public void setAmount(int i10) {
        this.amount = i10;
    }

    public void setAppBlockList(List<HomeCareAppBlockBean> list) {
        this.appBlockList = list;
    }

    public void setNeedToUpdate(boolean z10) {
        this.isNeedToUpdate = z10;
    }

    public void setVersion(int i10) {
        this.version = i10;
    }
}
