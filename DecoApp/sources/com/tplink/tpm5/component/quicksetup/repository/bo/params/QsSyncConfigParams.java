package com.tplink.tpm5.component.quicksetup.repository.bo.params;

import com.google.gson.annotations.SerializedName;

public class QsSyncConfigParams {
    @SerializedName("check_link")
    private boolean checkLink;

    public QsSyncConfigParams(boolean z10) {
        this.checkLink = z10;
    }

    public boolean isCheckLink() {
        return this.checkLink;
    }

    public void setCheckLink(boolean z10) {
        this.checkLink = z10;
    }
}
