package com.tplink.tpm5.component.antivirus.tm.viewmodel;

import io.reactivex.z;
import ol.o;

public final /* synthetic */ class h implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f60044a;

    public /* synthetic */ h(int i10) {
        this.f60044a = i10;
    }

    public final Object apply(Object obj) {
        return ((z) obj).flatMap(new a(this.f60044a));
    }
}
