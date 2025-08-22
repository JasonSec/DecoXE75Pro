package com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.FilterLevelDetailBean;

public class OwnerModifyFilterLevelParams {
    @SerializedName("filter_level")
    private EnumTMPParentalControlFilterLevel filterLevel;
    @SerializedName("filter_level_detail")
    private FilterLevelDetailBean filterLevelDetailBean;
    @SerializedName("owner_id")
    private String ownerId;

    public EnumTMPParentalControlFilterLevel getFilterLevel() {
        return this.filterLevel;
    }

    public FilterLevelDetailBean getFilterLevelDetailBean() {
        return this.filterLevelDetailBean;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public void setFilterLevel(EnumTMPParentalControlFilterLevel enumTMPParentalControlFilterLevel) {
        this.filterLevel = enumTMPParentalControlFilterLevel;
    }

    public void setFilterLevelDetailBean(FilterLevelDetailBean filterLevelDetailBean2) {
        this.filterLevelDetailBean = filterLevelDetailBean2;
    }

    public void setOwnerId(String str) {
        this.ownerId = str;
    }
}
