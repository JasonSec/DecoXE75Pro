package com.tplink.libtpnetwork.utils;

import io.reactivex.e0;
import io.reactivex.f0;
import io.reactivex.z;

public final /* synthetic */ class f implements f0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Class f56997a;

    public /* synthetic */ f(Class cls) {
        this.f56997a = cls;
    }

    public final e0 a(z zVar) {
        return zVar.filter(new h()).map(new i(this.f56997a));
    }
}
