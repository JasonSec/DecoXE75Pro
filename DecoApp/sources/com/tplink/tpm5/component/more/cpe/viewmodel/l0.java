package com.tplink.tpm5.component.more.cpe.viewmodel;

import io.reactivex.z;
import ol.o;

public final /* synthetic */ class l0 implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f62235a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f62236b;

    public /* synthetic */ l0(int i10, long j10) {
        this.f62235a = i10;
        this.f62236b = j10;
    }

    public final Object apply(Object obj) {
        return ((z) obj).flatMap(new n0(this.f62235a, this.f62236b));
    }
}
