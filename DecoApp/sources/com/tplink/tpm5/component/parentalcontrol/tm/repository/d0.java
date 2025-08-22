package com.tplink.tpm5.component.parentalcontrol.tm.repository;

import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import ol.o;

public final /* synthetic */ class d0 implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ u0 f75799a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OwnerBean f75800b;

    public /* synthetic */ d0(u0 u0Var, OwnerBean ownerBean) {
        this.f75799a = u0Var;
        this.f75800b = ownerBean;
    }

    public final Object apply(Object obj) {
        return this.f75799a.M1(this.f75800b, (Throwable) obj);
    }
}
