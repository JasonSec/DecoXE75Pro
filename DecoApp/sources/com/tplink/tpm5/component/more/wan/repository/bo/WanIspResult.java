package com.tplink.tpm5.component.more.wan.repository.bo;

import com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4WanBean;
import com.tplink.tpm5.component.more.wan.repository.bo.result.WanIPv4Result;
import com.tplink.tpm5.component.more.wan.repository.bo.result.WanIPv6Result;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsIspBean;
import java.io.Serializable;

public class WanIspResult implements Serializable {
    private static final long serialVersionUID = 203431427058456263L;
    private WanIPv4Result ipv4;
    private WanIPv6Result ipv6;
    private QsIspBean isp;
    private VlanBean vlan;

    public WanIspResult() {
    }

    public WanIspResult(IPv4WanBean iPv4WanBean) {
        WanIPv4Result wanIPv4Result = new WanIPv4Result();
        wanIPv4Result.setIPv4WanBean(iPv4WanBean);
        this.ipv4 = wanIPv4Result;
    }

    public WanIPv4Result getIpv4() {
        return this.ipv4;
    }

    public WanIPv6Result getIpv6() {
        return this.ipv6;
    }

    public QsIspBean getIsp() {
        return this.isp;
    }

    public VlanBean getVlan() {
        return this.vlan;
    }

    public void setIpv4(WanIPv4Result wanIPv4Result) {
        this.ipv4 = wanIPv4Result;
    }

    public void setIpv6(WanIPv6Result wanIPv6Result) {
        this.ipv6 = wanIPv6Result;
    }

    public void setIsp(QsIspBean qsIspBean) {
        this.isp = qsIspBean;
    }

    public void setVlan(VlanBean vlanBean) {
        this.vlan = vlanBean;
    }
}
