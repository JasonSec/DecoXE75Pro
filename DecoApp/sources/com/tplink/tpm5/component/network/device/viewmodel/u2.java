package com.tplink.tpm5.component.network.device.viewmodel;

import io.reactivex.z;
import ol.o;

public final /* synthetic */ class u2 implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ long f73968a;

    public /* synthetic */ u2(long j10) {
        this.f73968a = j10;
    }

    public final Object apply(Object obj) {
        return ((z) obj).flatMap(new q1(this.f73968a));
    }
}
