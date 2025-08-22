package com.tplink.tpm5.component.more.vlan.repository.bo.params;

import com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode;
import com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean;

public class VlanParams {
    private VlanBean vlan;

    public VlanParams(VlanBean vlanBean) {
        this.vlan = vlanBean;
        if (vlanBean.getEnable() != null && vlanBean.getEnable().booleanValue() && !EnumVLANMode.CUSTOM.getVlanIspName().equals(vlanBean.getIspName())) {
            this.vlan.setPriority(0);
            this.vlan.setEnableQTag(Boolean.TRUE);
        }
    }

    public VlanBean getVlan() {
        return this.vlan;
    }

    public void setVlan(VlanBean vlanBean) {
        this.vlan = vlanBean;
    }
}
