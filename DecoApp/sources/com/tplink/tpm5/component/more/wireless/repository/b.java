package com.tplink.tpm5.component.more.wireless.repository;

import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandwidthSwitchBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.result.BandwidthSwitchSettingResult;
import ol.o;

public final /* synthetic */ class b implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f70976a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WirelessBandwidthSwitchBean f70977b;

    public /* synthetic */ b(e eVar, WirelessBandwidthSwitchBean wirelessBandwidthSwitchBean) {
        this.f70976a = eVar;
        this.f70977b = wirelessBandwidthSwitchBean;
    }

    public final Object apply(Object obj) {
        return this.f70976a.u(this.f70977b, (BandwidthSwitchSettingResult) obj);
    }
}
