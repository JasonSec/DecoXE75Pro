package com.tplink.tpm5.component.parentalcontrol.tm.repository;

import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import java.util.concurrent.Callable;

public final /* synthetic */ class r implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OwnerBean f75845a;

    public /* synthetic */ r(OwnerBean ownerBean) {
        this.f75845a = ownerBean;
    }

    public final Object call() {
        return u0.d1(this.f75845a);
    }
}
