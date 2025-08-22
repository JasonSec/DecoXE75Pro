package com.tplink.tpm5.component.more.optimization.tm.viewmodel;

import com.tplink.tpm5.component.more.optimization.tm.repository.bo.NetworkOptimizeInfoResult;
import ol.g;

public final /* synthetic */ class h implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j f64103a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f64104b;

    public /* synthetic */ h(j jVar, long j10) {
        this.f64103a = jVar;
        this.f64104b = j10;
    }

    public final void accept(Object obj) {
        this.f64103a.c0(this.f64104b, (NetworkOptimizeInfoResult) obj);
    }
}
