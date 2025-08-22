package com.tplink.tpm5.component.more.firewall_ipv6.repository.bo.results;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.firewall_ipv6.repository.bo.FirewallBean;
import java.util.ArrayList;
import java.util.List;

public class FirewallResult {
    @SerializedName("firewall_list")
    private List<FirewallBean> firewallList;
    @SerializedName("firewall_list_limit")
    private int firewallListLimit;

    public FirewallResult() {
        this.firewallList = new ArrayList();
    }

    public FirewallResult(int i10, List<FirewallBean> list) {
        new ArrayList();
        this.firewallListLimit = i10;
        this.firewallList = list;
    }

    public List<FirewallBean> getFirewallList() {
        return this.firewallList;
    }

    public int getFirewallListLimit() {
        return this.firewallListLimit;
    }

    public void setFirewallList(List<FirewallBean> list) {
        this.firewallList = list;
    }

    public void setFirewallListLimit(int i10) {
        this.firewallListLimit = i10;
    }
}
