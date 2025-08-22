package com.tplink.tpm5.component.parentalcontrol.tm.repository;

import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import ol.o;

public final /* synthetic */ class d implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ u0 f75797a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OwnerBean f75798b;

    public /* synthetic */ d(u0 u0Var, OwnerBean ownerBean) {
        this.f75797a = u0Var;
        this.f75798b = ownerBean;
    }

    public final Object apply(Object obj) {
        return this.f75797a.J1(this.f75798b, (Throwable) obj);
    }
}
