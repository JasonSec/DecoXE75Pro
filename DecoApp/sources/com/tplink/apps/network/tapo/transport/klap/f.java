package com.tplink.apps.network.tapo.transport.klap;

import ol.r;

public final /* synthetic */ class f implements r {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IotKLAPTransport f44814a;

    public /* synthetic */ f(IotKLAPTransport iotKLAPTransport) {
        this.f44814a = iotKLAPTransport;
    }

    public final boolean test(Object obj) {
        return IotKLAPTransport.postRequest$lambda$8(this.f44814a, (Throwable) obj);
    }
}
