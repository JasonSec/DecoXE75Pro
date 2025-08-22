package com.tplink.tpm5.component.parentalcontrol.tm.repository;

import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import java.util.concurrent.Callable;

public final /* synthetic */ class b implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OwnerBean f75793a;

    public /* synthetic */ b(OwnerBean ownerBean) {
        this.f75793a = ownerBean;
    }

    public final Object call() {
        return u0.H1(this.f75793a);
    }
}
