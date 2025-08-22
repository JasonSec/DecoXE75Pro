package com.tplink.tpm5.component.more.backhaul.repository;

import com.tplink.tpm5.component.more.backhaul.repository.bo.BackhaulOptimizationBean;
import java.util.concurrent.Callable;

public final /* synthetic */ class c implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BackhaulOptimizationBean f61339a;

    public /* synthetic */ c(BackhaulOptimizationBean backhaulOptimizationBean) {
        this.f61339a = backhaulOptimizationBean;
    }

    public final Object call() {
        return f.n(this.f61339a);
    }
}
