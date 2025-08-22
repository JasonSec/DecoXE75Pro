package com.tplink.tpm5.component.more.wireless.viewmodel;

import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean;
import ol.g;

public final /* synthetic */ class i0 implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r1 f71784a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WirelessGuestBean.BandwidthLimit f71785b;

    public /* synthetic */ i0(r1 r1Var, WirelessGuestBean.BandwidthLimit bandwidthLimit) {
        this.f71784a = r1Var;
        this.f71785b = bandwidthLimit;
    }

    public final void accept(Object obj) {
        this.f71784a.w2(this.f71785b, (WirelessInfoBean) obj);
    }
}
