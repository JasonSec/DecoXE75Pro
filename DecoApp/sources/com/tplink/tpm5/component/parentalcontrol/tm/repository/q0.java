package com.tplink.tpm5.component.parentalcontrol.tm.repository;

import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.result.OwnerAddNewResult;
import ol.o;

public final /* synthetic */ class q0 implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OwnerBean f75844a;

    public /* synthetic */ q0(OwnerBean ownerBean) {
        this.f75844a = ownerBean;
    }

    public final Object apply(Object obj) {
        return u0.X0(this.f75844a, (OwnerAddNewResult) obj);
    }
}
