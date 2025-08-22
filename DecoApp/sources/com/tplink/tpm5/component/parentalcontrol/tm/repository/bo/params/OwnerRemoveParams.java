package com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

public class OwnerRemoveParams {
    @SerializedName("owner_list")
    private List<String> ownerIdList;

    public OwnerRemoveParams() {
        this.ownerIdList = new ArrayList();
    }

    public OwnerRemoveParams(List<String> list) {
        new ArrayList();
        this.ownerIdList = list;
    }

    public List<String> getOwnerIdList() {
        return this.ownerIdList;
    }

    public void setOwnerIdList(List<String> list) {
        this.ownerIdList = list;
    }
}
