package com.tplink.tpm5.component.network.client.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBlockBean;
import java.io.Serializable;
import java.util.List;

public class ClientBlockParams implements Serializable {
    @SerializedName("client_list")
    private List<ClientBlockBean> clientBlockList;

    public ClientBlockParams(List<ClientBlockBean> list) {
        this.clientBlockList = list;
    }

    public List<ClientBlockBean> getClientBlockList() {
        return this.clientBlockList;
    }

    public void setClientBlockList(List<ClientBlockBean> list) {
        this.clientBlockList = list;
    }
}
