package com.tplink.tpm5.component.network.client.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import java.io.Serializable;
import java.util.List;

public class ClientSetParams implements Serializable {
    @SerializedName("client_list")
    private List<ClientBean> clientList;

    public ClientSetParams(List<ClientBean> list) {
        this.clientList = list;
    }

    public List<ClientBean> getClientList() {
        return this.clientList;
    }

    public void setClientList(List<ClientBean> list) {
        this.clientList = list;
    }
}
