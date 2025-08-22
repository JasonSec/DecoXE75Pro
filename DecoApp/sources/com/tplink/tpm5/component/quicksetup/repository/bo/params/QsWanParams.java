package com.tplink.tpm5.component.quicksetup.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeProfileBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsDslWanBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsIspBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsMacCloneBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsVlanBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsWanIPv6Bean;

public class QsWanParams {
    @SerializedName("mobile_cpe")
    private CpeProfileBean cpeWan;
    @SerializedName("dsl_wan")
    private QsDslWanBean dslWan;
    private QsWanBean ipv4;
    private QsWanIPv6Bean ipv6;
    private QsIspBean isp;
    @SerializedName("mac_clone")
    private QsMacCloneBean macClone;
    private QsVlanBean vlan;

    public QsWanParams() {
    }

    public QsWanParams(CpeProfileBean cpeProfileBean) {
        this.cpeWan = cpeProfileBean;
    }

    public QsWanParams(QsDslWanBean qsDslWanBean) {
        this.dslWan = qsDslWanBean;
    }

    public QsWanParams(QsWanBean qsWanBean, QsVlanBean qsVlanBean, QsMacCloneBean qsMacCloneBean, QsWanIPv6Bean qsWanIPv6Bean) {
        this.ipv4 = qsWanBean;
        this.vlan = qsVlanBean;
        this.macClone = qsMacCloneBean;
        this.ipv6 = qsWanIPv6Bean;
    }

    public CpeProfileBean getCpeWan() {
        return this.cpeWan;
    }

    public QsDslWanBean getDslWan() {
        return this.dslWan;
    }

    public QsWanBean getIpv4() {
        return this.ipv4;
    }

    public QsWanIPv6Bean getIpv6() {
        return this.ipv6;
    }

    public QsIspBean getIsp() {
        return this.isp;
    }

    public QsMacCloneBean getMacClone() {
        return this.macClone;
    }

    public QsVlanBean getVlan() {
        return this.vlan;
    }

    public void setCpeWan(CpeProfileBean cpeProfileBean) {
        this.cpeWan = cpeProfileBean;
    }

    public void setDslWan(QsDslWanBean qsDslWanBean) {
        this.dslWan = qsDslWanBean;
    }

    public void setIpv4(QsWanBean qsWanBean) {
        this.ipv4 = qsWanBean;
    }

    public void setIpv6(QsWanIPv6Bean qsWanIPv6Bean) {
        this.ipv6 = qsWanIPv6Bean;
    }

    public void setIsp(QsIspBean qsIspBean) {
        this.isp = qsIspBean;
    }

    public void setMacClone(QsMacCloneBean qsMacCloneBean) {
        this.macClone = qsMacCloneBean;
    }

    public void setVlan(QsVlanBean qsVlanBean) {
        this.vlan = qsVlanBean;
    }
}
