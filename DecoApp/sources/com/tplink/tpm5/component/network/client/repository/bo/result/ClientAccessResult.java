package com.tplink.tpm5.component.network.client.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.network.client.repository.bo.ClientAccessBean;
import java.util.List;

public class ClientAccessResult {
    @SerializedName("client_list")
    private List<ClientAccessBean> clientList;
    @SerializedName("max_count")
    private Integer maxCount;

    public List<ClientAccessBean> getClientList() {
        return this.clientList;
    }

    public Integer getMaxCount() {
        return this.maxCount;
    }

    public void setClientList(List<ClientAccessBean> list) {
        this.clientList = list;
    }

    public void setMaxCount(Integer num) {
        this.maxCount = num;
    }
}
