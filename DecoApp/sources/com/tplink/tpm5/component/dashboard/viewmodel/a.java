package com.tplink.tpm5.component.dashboard.viewmodel;

import io.reactivex.z;
import java.util.List;
import ol.o;

public final /* synthetic */ class a implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ List f60937a;

    public /* synthetic */ a(List list) {
        this.f60937a = list;
    }

    public final Object apply(Object obj) {
        return z.mergeDelayError(this.f60937a, 1);
    }
}
