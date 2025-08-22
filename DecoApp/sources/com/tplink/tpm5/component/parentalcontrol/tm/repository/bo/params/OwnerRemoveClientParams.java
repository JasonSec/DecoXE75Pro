package com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

public class OwnerRemoveClientParams {
    @SerializedName("client_list")
    private List<String> clientList;
    @SerializedName("owner_id")
    private String ownerId;

    public OwnerRemoveClientParams() {
        this.clientList = new ArrayList();
    }

    public OwnerRemoveClientParams(String str, List<String> list) {
        new ArrayList();
        this.ownerId = str;
        this.clientList = list;
    }

    public List<String> getClientList() {
        return this.clientList;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public void setClientList(List<String> list) {
        this.clientList = list;
    }

    public void setOwnerId(String str) {
        this.ownerId = str;
    }
}
