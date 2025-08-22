package com.tplink.tpm5.component.more.workingmode.viewmodel;

import io.reactivex.z;

public final /* synthetic */ class o implements ol.o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f72080a;

    public /* synthetic */ o(int i10) {
        this.f72080a = i10;
    }

    public final Object apply(Object obj) {
        return ((z) obj).flatMap(new i(this.f72080a));
    }
}
