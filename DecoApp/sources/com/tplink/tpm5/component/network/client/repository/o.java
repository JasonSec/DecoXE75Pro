package com.tplink.tpm5.component.network.client.repository;

import io.reactivex.disposables.b;
import java.util.List;
import ol.g;

public final /* synthetic */ class o implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k0 f72523a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f72524b;

    public /* synthetic */ o(k0 k0Var, List list) {
        this.f72523a = k0Var;
        this.f72524b = list;
    }

    public final void accept(Object obj) {
        this.f72523a.m1(this.f72524b, (b) obj);
    }
}
