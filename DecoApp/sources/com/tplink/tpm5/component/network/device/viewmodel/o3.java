package com.tplink.tpm5.component.network.device.viewmodel;

import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.concurrent.TimeUnit;
import ol.o;

public final /* synthetic */ class o3 implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f73902a;

    public /* synthetic */ o3(int i10) {
        this.f73902a = i10;
    }

    public final Object apply(Object obj) {
        return ((z) obj).delay((long) this.f73902a, TimeUnit.SECONDS, b.i());
    }
}
