package com.tplink.tpm5.component.network.device.viewmodel;

import io.reactivex.z;
import ol.o;

public final /* synthetic */ class e1 implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ long f73791a;

    public /* synthetic */ e1(long j10) {
        this.f73791a = j10;
    }

    public final Object apply(Object obj) {
        return ((z) obj).flatMap(new k0(this.f73791a));
    }
}
