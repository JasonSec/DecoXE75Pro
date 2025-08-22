package com.tplink.tpm5.component.network.device.viewmodel;

import io.reactivex.z;
import java.util.concurrent.TimeUnit;
import ol.o;

public final /* synthetic */ class b implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ long f73769a;

    public /* synthetic */ b(long j10) {
        this.f73769a = j10;
    }

    public final Object apply(Object obj) {
        return ((z) obj).delay(2 - this.f73769a, TimeUnit.SECONDS, io.reactivex.schedulers.b.i());
    }
}
