package com.tplink.tpm5.component.network.client.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class ClientAccessSetParams {
    @SerializedName("client_list")
    private List<String> clientList;
    private boolean enable;

    public List<String> getClientList() {
        return this.clientList;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setClientList(List<String> list) {
        this.clientList = list;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }
}
