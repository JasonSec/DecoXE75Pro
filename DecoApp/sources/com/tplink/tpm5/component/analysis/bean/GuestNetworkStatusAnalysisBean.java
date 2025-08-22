package com.tplink.tpm5.component.analysis.bean;

import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean;
import rd.b;

public class GuestNetworkStatusAnalysisBean {
    @SerializedName("band2&5")
    private WirelessGuestBean band2n5;
    private WirelessGuestBean band6;

    public GuestNetworkStatusAnalysisBean() {
    }

    public GuestNetworkStatusAnalysisBean(WirelessGuestBean wirelessGuestBean, WirelessGuestBean wirelessGuestBean2, boolean z10) {
        if (wirelessGuestBean != null) {
            WirelessGuestBean wirelessGuestBean3 = new WirelessGuestBean();
            this.band2n5 = wirelessGuestBean3;
            wirelessGuestBean3.setEnable(Boolean.valueOf(Boolean.TRUE.equals(wirelessGuestBean.getEnable()) || z10));
            this.band2n5.setEncryptionMode(wirelessGuestBean.getEncryptionMode());
            this.band2n5.setAccessDuration(wirelessGuestBean.getAccessDuration());
            this.band2n5.setRemainTime(wirelessGuestBean.getRemainTime());
            this.band2n5.setBandwidthLimit(wirelessGuestBean.getBandwidthLimit());
        }
        if (wirelessGuestBean2 != null) {
            WirelessGuestBean wirelessGuestBean4 = new WirelessGuestBean();
            this.band6 = wirelessGuestBean4;
            wirelessGuestBean4.setEnable(wirelessGuestBean2.getEnable());
            this.band6.setEncryptionMode(wirelessGuestBean2.getEncryptionMode());
        }
    }

    public WirelessGuestBean getBand2n5() {
        return this.band2n5;
    }

    public WirelessGuestBean getBand6() {
        return this.band6;
    }

    public void setBand2n5(WirelessGuestBean wirelessGuestBean) {
        this.band2n5 = wirelessGuestBean;
    }

    public void setBand6(WirelessGuestBean wirelessGuestBean) {
        this.band6 = wirelessGuestBean;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
