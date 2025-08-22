package com.tplink.tpm5.component.network.scaffold.viewmodel;

import io.reactivex.j;
import io.reactivex.schedulers.b;
import java.util.concurrent.TimeUnit;
import ol.o;

public final /* synthetic */ class o1 implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ long f75078a;

    public /* synthetic */ o1(long j10) {
        this.f75078a = j10;
    }

    public final Object apply(Object obj) {
        return ((j) obj).E1(60 - this.f75078a, TimeUnit.SECONDS, b.i());
    }
}
