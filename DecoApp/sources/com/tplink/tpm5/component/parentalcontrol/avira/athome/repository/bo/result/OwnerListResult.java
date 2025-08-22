package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.OwnerBean;
import java.util.List;

public class OwnerListResult {
    @SerializedName("black_list_max_count")
    private int blackListMaxCount;
    @SerializedName("client_owner_max_count")
    private int clientOwnerMaxCount;
    @SerializedName("dpi_app_limit_list_max_count")
    private int dpiAppLimitListMaxCount;
    @SerializedName("support_adjust_time")
    private boolean isAdjustTimeSupport;
    @SerializedName("owner_list")
    private List<OwnerBean> ownerList;
    @SerializedName("owner_max_count")
    private int ownerMaxCount;
    @SerializedName("white_list_max_count")
    private int whiteListMaxCount;

    public int getBlackListMaxCount() {
        return this.blackListMaxCount;
    }

    public int getClientOwnerMaxCount() {
        return this.clientOwnerMaxCount;
    }

    public int getDpiAppLimitListMaxCount() {
        return this.dpiAppLimitListMaxCount;
    }

    public List<OwnerBean> getOwnerList() {
        return this.ownerList;
    }

    public int getOwnerMaxCount() {
        return this.ownerMaxCount;
    }

    public int getWhiteListMaxCount() {
        return this.whiteListMaxCount;
    }

    public boolean isAdjustTimeSupport() {
        return this.isAdjustTimeSupport;
    }

    public void setAdjustTimeSupport(boolean z10) {
        this.isAdjustTimeSupport = z10;
    }

    public void setBlackListMaxCount(int i10) {
        this.blackListMaxCount = i10;
    }

    public void setClientOwnerMaxCount(int i10) {
        this.clientOwnerMaxCount = i10;
    }

    public void setDpiAppLimitListMaxCount(int i10) {
        this.dpiAppLimitListMaxCount = i10;
    }

    public void setOwnerList(List<OwnerBean> list) {
        this.ownerList = list;
    }

    public void setOwnerMaxCount(int i10) {
        this.ownerMaxCount = i10;
    }

    public void setWhiteListMaxCount(int i10) {
        this.whiteListMaxCount = i10;
    }
}
