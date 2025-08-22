package com.tplink.tpm5.component.more.firewall_ipv6.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.firewall_ipv6.repository.bo.FirewallBean;
import java.util.ArrayList;
import java.util.List;

public class FirewallParams {
    @SerializedName("firewall_list")
    private List<FirewallBean> firewallList;

    public FirewallParams() {
        this.firewallList = new ArrayList();
    }

    public FirewallParams(List<FirewallBean> list) {
        new ArrayList();
        this.firewallList = list;
    }

    public List<FirewallBean> getFirewallList() {
        return this.firewallList;
    }

    public void setFirewallList(List<FirewallBean> list) {
        this.firewallList = list;
    }
}
