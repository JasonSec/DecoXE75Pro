package com.tplink.tpm5.component.antivirus.tm.viewmodel;

import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.concurrent.TimeUnit;
import ol.o;

public final /* synthetic */ class i implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f60046a;

    public /* synthetic */ i(int i10) {
        this.f60046a = i10;
    }

    public final Object apply(Object obj) {
        return ((z) obj).delay((long) (60 - this.f60046a), TimeUnit.SECONDS, b.i());
    }
}
