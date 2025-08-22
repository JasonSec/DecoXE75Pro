package com.tplink.tpm5.component.network.client.viewmodel;

import io.reactivex.z;
import ol.o;

public final /* synthetic */ class y2 implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ long f73165a;

    public /* synthetic */ y2(long j10) {
        this.f73165a = j10;
    }

    public final Object apply(Object obj) {
        return ((z) obj).flatMap(new d3(this.f73165a));
    }
}
