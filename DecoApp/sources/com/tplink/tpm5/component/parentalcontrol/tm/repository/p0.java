package com.tplink.tpm5.component.parentalcontrol.tm.repository;

import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.result.OwnerAddNewResult;
import ol.o;

public final /* synthetic */ class p0 implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ u0 f75840a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OwnerBean f75841b;

    public /* synthetic */ p0(u0 u0Var, OwnerBean ownerBean) {
        this.f75840a = u0Var;
        this.f75841b = ownerBean;
    }

    public final Object apply(Object obj) {
        return this.f75840a.W0(this.f75841b, (OwnerAddNewResult) obj);
    }
}
