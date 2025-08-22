package com.tplink.tpm5.component.more.wireless.viewmodel;

import io.reactivex.z;
import ol.o;

public final /* synthetic */ class d implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ long f71720a;

    public /* synthetic */ d(long j10) {
        this.f71720a = j10;
    }

    public final Object apply(Object obj) {
        return ((z) obj).flatMap(new j(this.f71720a));
    }
}
