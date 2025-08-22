package com.tplink.apps.network.tapo.bean.quicksetup.result;

import com.google.gson.annotations.SerializedName;

public class InheritInfoResult {
    @SerializedName("inherit_status")
    private boolean inheritStatus;

    public boolean isInheritStatus() {
        return this.inheritStatus;
    }

    public void setInheritStatus(boolean z10) {
        this.inheritStatus = z10;
    }
}
