package com.tplink.tpm5.component.more.managers.repository;

import java.util.List;
import java.util.concurrent.Callable;

public final /* synthetic */ class f implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l f63843a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f63844b;

    public /* synthetic */ f(l lVar, List list) {
        this.f63843a = lVar;
        this.f63844b = list;
    }

    public final Object call() {
        return this.f63843a.F(this.f63844b);
    }
}
