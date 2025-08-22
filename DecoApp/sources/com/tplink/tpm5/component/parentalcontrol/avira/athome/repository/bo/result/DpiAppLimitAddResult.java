package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.DpiAppLimitBean;

public class DpiAppLimitAddResult {
    @SerializedName("dpi_app_limit")
    private DpiAppLimitBean dpiAppLimitBean;

    public DpiAppLimitBean getDpiAppLimitBean() {
        return this.dpiAppLimitBean;
    }

    public void setDpiAppLimitBean(DpiAppLimitBean dpiAppLimitBean2) {
        this.dpiAppLimitBean = dpiAppLimitBean2;
    }
}
