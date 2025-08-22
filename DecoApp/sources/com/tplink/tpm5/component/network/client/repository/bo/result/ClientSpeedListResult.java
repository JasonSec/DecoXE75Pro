package com.tplink.tpm5.component.network.client.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.network.client.repository.bo.ClientSpeedBean;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class ClientSpeedListResult implements Serializable {
    @SerializedName("client_list_speed")
    private List<ClientSpeedBean> clientSpeedList = new ArrayList();

    public List<ClientSpeedBean> getClientSpeedList() {
        return this.clientSpeedList;
    }

    public void setClientSpeedList(List<ClientSpeedBean> list) {
        this.clientSpeedList = list;
    }
}
