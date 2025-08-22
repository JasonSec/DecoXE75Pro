package com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class HomeCareAppLimitRemoveParams {
    @SerializedName("dpi_app_limit_id_list")
    private List<Integer> dpiAppLimitIdList;
    @SerializedName("owner_id")
    private String ownerId;

    public List<Integer> getDpiAppLimitIdList() {
        return this.dpiAppLimitIdList;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public void setDpiAppLimitIdList(List<Integer> list) {
        this.dpiAppLimitIdList = list;
    }

    public void setOwnerId(String str) {
        this.ownerId = str;
    }
}
