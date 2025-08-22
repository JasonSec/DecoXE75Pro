package com.tplink.tpm5.component.network.device.viewmodel;

import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.concurrent.TimeUnit;
import ol.o;

public final /* synthetic */ class j3 implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f73865a;

    public /* synthetic */ j3(int i10) {
        this.f73865a = i10;
    }

    public final Object apply(Object obj) {
        return z.just(Boolean.TRUE).delay((long) this.f73865a, TimeUnit.SECONDS, b.i());
    }
}
