package com.tplink.tpm5.component.more.firewall_ipv6.repository.bo.results;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.firewall_ipv6.repository.bo.IPv6ClientBean;
import java.util.ArrayList;
import java.util.List;

public class IPv6ClientResult {
    @SerializedName("client_list")
    private List<IPv6ClientBean> clientList = new ArrayList();

    public List<IPv6ClientBean> getClientList() {
        return this.clientList;
    }

    public void setClientList(List<IPv6ClientBean> list) {
        this.clientList = list;
    }
}
