package com.tplink.tpm5.component.parentalcontrol.tm.repository;

import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import java.util.concurrent.Callable;

public final /* synthetic */ class u implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OwnerBean f75853a;

    public /* synthetic */ u(OwnerBean ownerBean) {
        this.f75853a = ownerBean;
    }

    public final Object call() {
        return u0.a1(this.f75853a);
    }
}
