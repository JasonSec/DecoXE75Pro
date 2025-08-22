package com.tplink.tpm5.component.network.scaffold.viewmodel;

import io.reactivex.z;
import java.util.List;
import ol.o;

public final /* synthetic */ class k1 implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ List f75060a;

    public /* synthetic */ k1(List list) {
        this.f75060a = list;
    }

    public final Object apply(Object obj) {
        return z.mergeDelayError(this.f75060a, 1);
    }
}
