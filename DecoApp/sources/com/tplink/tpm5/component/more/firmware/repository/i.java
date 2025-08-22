package com.tplink.tpm5.component.more.firmware.repository;

import com.tplink.tpm5.component.more.firmware.repository.bo.AutoUpdateBean;
import ol.o;

public final /* synthetic */ class i implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m f62892a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AutoUpdateBean f62893b;

    public /* synthetic */ i(m mVar, AutoUpdateBean autoUpdateBean) {
        this.f62892a = mVar;
        this.f62893b = autoUpdateBean;
    }

    public final Object apply(Object obj) {
        return this.f62892a.Z(this.f62893b, (Boolean) obj);
    }
}
