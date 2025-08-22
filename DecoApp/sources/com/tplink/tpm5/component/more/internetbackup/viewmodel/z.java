package com.tplink.tpm5.component.more.internetbackup.viewmodel;

import com.tplink.tpm5.component.more.internetbackup.repository.bo.results.HotspotInternetTestResult;
import ol.o;

public final /* synthetic */ class z implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k0 f63401a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Integer f63402b;

    public /* synthetic */ z(k0 k0Var, Integer num) {
        this.f63401a = k0Var;
        this.f63402b = num;
    }

    public final Object apply(Object obj) {
        return this.f63401a.x0(this.f63402b, (HotspotInternetTestResult) obj);
    }
}
