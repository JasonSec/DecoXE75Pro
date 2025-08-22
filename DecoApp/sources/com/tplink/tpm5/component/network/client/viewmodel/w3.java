package com.tplink.tpm5.component.network.client.viewmodel;

import com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean;
import ol.o;

public final /* synthetic */ class w3 implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b4 f73151a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ NetworkDeviceBean f73152b;

    public /* synthetic */ w3(b4 b4Var, NetworkDeviceBean networkDeviceBean) {
        this.f73151a = b4Var;
        this.f73152b = networkDeviceBean;
    }

    public final Object apply(Object obj) {
        return this.f73151a.E(this.f73152b, (Boolean) obj);
    }
}
