package com.tplink.apps.network.tapo.bean.quicksetup.params;

import com.google.gson.annotations.SerializedName;

public class InheritInfoParams {
    @SerializedName("is_inherit")
    private boolean isInherit;

    public InheritInfoParams(boolean z10) {
        this.isInherit = z10;
    }

    public boolean isInherit() {
        return this.isInherit;
    }

    public void setInherit(boolean z10) {
        this.isInherit = z10;
    }
}
