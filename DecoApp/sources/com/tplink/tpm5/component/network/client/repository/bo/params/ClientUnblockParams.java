package com.tplink.tpm5.component.network.client.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class ClientUnblockParams {
    @SerializedName("client_list")
    private List<String> clientList;

    public ClientUnblockParams() {
    }

    public ClientUnblockParams(List<String> list) {
        this.clientList = list;
    }

    public List<String> getClientList() {
        return this.clientList;
    }

    public void setClientList(List<String> list) {
        this.clientList = list;
    }
}
