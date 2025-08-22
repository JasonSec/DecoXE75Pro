package com.tplink.tpm5.component.more.backhaul.repository;

import com.tplink.tpm5.component.more.backhaul.repository.bo.BackhaulOptimizationBean;
import ol.o;

public final /* synthetic */ class d implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f f61340a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BackhaulOptimizationBean f61341b;

    public /* synthetic */ d(f fVar, BackhaulOptimizationBean backhaulOptimizationBean) {
        this.f61340a = fVar;
        this.f61341b = backhaulOptimizationBean;
    }

    public final Object apply(Object obj) {
        return this.f61340a.o(this.f61341b, (Boolean) obj);
    }
}
