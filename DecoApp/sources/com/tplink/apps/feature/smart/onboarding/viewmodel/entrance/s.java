package com.tplink.apps.feature.smart.onboarding.viewmodel.entrance;

import io.reactivex.z;
import ol.o;

public final /* synthetic */ class s implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ long f42072a;

    public /* synthetic */ s(long j10) {
        this.f42072a = j10;
    }

    public final Object apply(Object obj) {
        return ((z) obj).flatMap(new t(this.f42072a));
    }
}
