package com.tplink.tpm5.component.network.client.viewmodel;

import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.concurrent.TimeUnit;
import ol.o;

public final /* synthetic */ class z2 implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ long f73169a;

    public /* synthetic */ z2(long j10) {
        this.f73169a = j10;
    }

    public final Object apply(Object obj) {
        return ((z) obj).delay(2 - this.f73169a, TimeUnit.SECONDS, b.i());
    }
}
