package com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel;

public class DefaultFilterLevelBean {
    @SerializedName("filter_level")
    private EnumTMPParentalControlFilterLevel filterLevel;
    @SerializedName("filter_level_detail")
    private DefaultFilterLevelDetailBean filterLevelDetailBean;

    public EnumTMPParentalControlFilterLevel getFilterLevel() {
        return this.filterLevel;
    }

    public DefaultFilterLevelDetailBean getFilterLevelDetailBean() {
        return this.filterLevelDetailBean;
    }

    public void setFilterLevel(EnumTMPParentalControlFilterLevel enumTMPParentalControlFilterLevel) {
        this.filterLevel = enumTMPParentalControlFilterLevel;
    }

    public void setFilterLevelDetailBean(DefaultFilterLevelDetailBean defaultFilterLevelDetailBean) {
        this.filterLevelDetailBean = defaultFilterLevelDetailBean;
    }
}
