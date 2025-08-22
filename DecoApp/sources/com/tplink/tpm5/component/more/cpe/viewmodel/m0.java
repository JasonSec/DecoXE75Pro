package com.tplink.tpm5.component.more.cpe.viewmodel;

import io.reactivex.z;
import java.util.concurrent.TimeUnit;
import ol.o;

public final /* synthetic */ class m0 implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f62242a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f62243b;

    public /* synthetic */ m0(int i10, long j10) {
        this.f62242a = i10;
        this.f62243b = j10;
    }

    public final Object apply(Object obj) {
        return ((z) obj).delay(((long) this.f62242a) - this.f62243b, TimeUnit.SECONDS);
    }
}
