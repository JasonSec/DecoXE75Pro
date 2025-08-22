package com.tplink.tpm5.component.network.client.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class ClientListResult implements Serializable {
    @SerializedName("client_list")
    private List<ClientBean> clientList = new ArrayList();
    @SerializedName("is_ipv6_client_priority_support")
    private boolean ipv6ClientPrioritySupport;
    @SerializedName("priority_count_max")
    private int priorityCountMax;
    @SerializedName("speed_limit_count_max")
    private int speedLimitCountMax;

    public List<ClientBean> getClientList() {
        return this.clientList;
    }

    public int getPriorityCountMax() {
        return this.priorityCountMax;
    }

    public int getSpeedLimitCountMax() {
        return this.speedLimitCountMax;
    }

    public boolean isIpv6ClientPrioritySupport() {
        return this.ipv6ClientPrioritySupport;
    }

    public void setClientList(List<ClientBean> list) {
        this.clientList = list;
    }

    public void setIpv6ClientPrioritySupport(boolean z10) {
        this.ipv6ClientPrioritySupport = z10;
    }

    public void setPriorityCountMax(int i10) {
        this.priorityCountMax = i10;
    }

    public void setSpeedLimitCountMax(int i10) {
        this.speedLimitCountMax = i10;
    }
}
