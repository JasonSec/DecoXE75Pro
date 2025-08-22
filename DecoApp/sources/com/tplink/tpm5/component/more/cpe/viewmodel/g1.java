package com.tplink.tpm5.component.more.cpe.viewmodel;

import com.tplink.tpm5.component.more.cpe.repository.bo.results.NetworkSearchResult;
import ol.o;

public final /* synthetic */ class g1 implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j1 f62216a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f62217b;

    public /* synthetic */ g1(j1 j1Var, long j10) {
        this.f62216a = j1Var;
        this.f62217b = j10;
    }

    public final Object apply(Object obj) {
        return this.f62216a.r(this.f62217b, (NetworkSearchResult) obj);
    }
}
