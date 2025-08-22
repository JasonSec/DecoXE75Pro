package com.tplink.libtpnetwork.mesh.repository;

import io.reactivex.z;
import java.util.List;
import ol.o;

public final /* synthetic */ class m1 implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ List f56686a;

    public /* synthetic */ m1(List list) {
        this.f56686a = list;
    }

    public final Object apply(Object obj) {
        return z.mergeDelayError(this.f56686a, 1);
    }
}
