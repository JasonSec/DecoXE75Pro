package com.tplink.tpm5.component.more.vlan.repository.bo.results;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean;
import java.io.Serializable;

public class VlanResult implements Serializable {
    @SerializedName("default_isp")
    private VlanBean defaultISP;
    @SerializedName("vlan")
    private VlanBean vlan;

    public VlanBean getDefaultISP() {
        return this.defaultISP;
    }

    public VlanBean getVlan() {
        return this.vlan;
    }

    public void setDefaultISP(VlanBean vlanBean) {
        this.defaultISP = vlanBean;
    }

    public void setVlan(VlanBean vlanBean) {
        this.vlan = vlanBean;
    }
}
