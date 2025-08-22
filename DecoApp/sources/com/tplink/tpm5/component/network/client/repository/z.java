package com.tplink.tpm5.component.network.client.repository;

import io.reactivex.disposables.b;
import java.util.List;
import ol.g;

public final /* synthetic */ class z implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k0 f72549a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f72550b;

    public /* synthetic */ z(k0 k0Var, List list) {
        this.f72549a = k0Var;
        this.f72550b = list;
    }

    public final void accept(Object obj) {
        this.f72549a.p1(this.f72550b, (b) obj);
    }
}
