package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class OwnerRemoveParams {
    @SerializedName("owner_list")
    private List<String> clientList;

    public OwnerRemoveParams() {
    }

    public OwnerRemoveParams(List<String> list) {
        this.clientList = list;
    }

    public List<String> getClientList() {
        return this.clientList;
    }

    public void setClientList(List<String> list) {
        this.clientList = list;
    }
}
