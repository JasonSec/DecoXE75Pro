package com.tplink.tpm5.component.more.report.tm.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class ParentalControlBean implements Serializable {
    @SerializedName("has_app_filter")
    private boolean hasAppFilter = true;
    private List<OwnerInfoBean> owners = new ArrayList();

    public List<OwnerInfoBean> getOwners() {
        return this.owners;
    }

    public boolean isHasAppFilter() {
        return this.hasAppFilter;
    }

    public void setHasAppFilter(boolean z10) {
        this.hasAppFilter = z10;
    }

    public void setOwners(List<OwnerInfoBean> list) {
        this.owners = list;
    }
}
