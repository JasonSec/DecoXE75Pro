package com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareAppLimitBean;

public class HomeCareAppLimitAddResult {
    @SerializedName("dpi_app_limit")
    private HomeCareAppLimitBean homeCareAppLimitBean;

    public HomeCareAppLimitBean getDpiAppLimitBean() {
        return this.homeCareAppLimitBean;
    }

    public void setDpiAppLimitBean(HomeCareAppLimitBean homeCareAppLimitBean2) {
        this.homeCareAppLimitBean = homeCareAppLimitBean2;
    }
}
