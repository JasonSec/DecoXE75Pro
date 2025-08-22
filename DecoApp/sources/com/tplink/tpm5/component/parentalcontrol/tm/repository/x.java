package com.tplink.tpm5.component.parentalcontrol.tm.repository;

import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import ol.o;

public final /* synthetic */ class x implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ u0 f75883a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OwnerBean f75884b;

    public /* synthetic */ x(u0 u0Var, OwnerBean ownerBean) {
        this.f75883a = u0Var;
        this.f75884b = ownerBean;
    }

    public final Object apply(Object obj) {
        return this.f75883a.c1(this.f75884b, (Throwable) obj);
    }
}
