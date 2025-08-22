package com.tplink.tpm5.component.network.scaffold.viewmodel;

import com.tplink.nbu.bean.abtest.AbTestInfoResult;
import ol.g;

public final /* synthetic */ class f implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h f75032a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AbTestInfoResult f75033b;

    public /* synthetic */ f(h hVar, AbTestInfoResult abTestInfoResult) {
        this.f75032a = hVar;
        this.f75033b = abTestInfoResult;
    }

    public final void accept(Object obj) {
        this.f75032a.v(this.f75033b, (Boolean) obj);
    }
}
