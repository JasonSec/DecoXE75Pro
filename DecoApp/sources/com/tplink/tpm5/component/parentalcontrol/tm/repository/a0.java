package com.tplink.tpm5.component.parentalcontrol.tm.repository;

import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import ol.o;

public final /* synthetic */ class a0 implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ u0 f75791a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OwnerBean f75792b;

    public /* synthetic */ a0(u0 u0Var, OwnerBean ownerBean) {
        this.f75791a = u0Var;
        this.f75792b = ownerBean;
    }

    public final Object apply(Object obj) {
        return this.f75791a.A1(this.f75792b, (Throwable) obj);
    }
}
