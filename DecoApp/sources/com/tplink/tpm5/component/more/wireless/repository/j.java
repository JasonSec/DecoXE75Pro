package com.tplink.tpm5.component.more.wireless.repository;

import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessChannelLimitsBean;
import ol.o;

public final /* synthetic */ class j implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m f71004a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WirelessChannelLimitsBean f71005b;

    public /* synthetic */ j(m mVar, WirelessChannelLimitsBean wirelessChannelLimitsBean) {
        this.f71004a = mVar;
        this.f71005b = wirelessChannelLimitsBean;
    }

    public final Object apply(Object obj) {
        return this.f71004a.l(this.f71005b, (Boolean) obj);
    }
}
