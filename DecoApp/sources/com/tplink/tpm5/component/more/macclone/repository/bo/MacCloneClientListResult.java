package com.tplink.tpm5.component.more.macclone.repository.bo;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import java.util.List;

public class MacCloneClientListResult {
    @SerializedName("client_list")
    private List<ClientBean> clientList;

    public List<ClientBean> getClientList() {
        return this.clientList;
    }

    public void setClientList(List<ClientBean> list) {
        this.clientList = list;
    }
}
