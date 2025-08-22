package com.tplink.tpm5.component.network.device.viewmodel;

import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.concurrent.TimeUnit;
import ol.o;

public final /* synthetic */ class v2 implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ long f73975a;

    public /* synthetic */ v2(long j10) {
        this.f73975a = j10;
    }

    public final Object apply(Object obj) {
        return ((z) obj).delay(60 - this.f73975a, TimeUnit.SECONDS, b.i());
    }
}
