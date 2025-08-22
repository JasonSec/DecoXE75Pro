package com.tplink.tpm5.component.network.device.viewmodel;

import io.reactivex.z;
import ol.o;

public final /* synthetic */ class n3 implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f73896a;

    public /* synthetic */ n3(int i10) {
        this.f73896a = i10;
    }

    public final Object apply(Object obj) {
        return ((z) obj).flatMap(new j3(this.f73896a));
    }
}
