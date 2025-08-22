package com.tplink.tpm5.component.parentalcontrol.tm.repository;

import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import ol.o;

public final /* synthetic */ class t implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ u0 f75850a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OwnerBean f75851b;

    public /* synthetic */ t(u0 u0Var, OwnerBean ownerBean) {
        this.f75850a = u0Var;
        this.f75851b = ownerBean;
    }

    public final Object apply(Object obj) {
        return this.f75850a.f1(this.f75851b, (Throwable) obj);
    }
}
