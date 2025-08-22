package com.tplink.tpm5.component.parentalcontrol.tm.repository;

import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import java.util.concurrent.Callable;

public final /* synthetic */ class b0 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OwnerBean f75794a;

    public /* synthetic */ b0(OwnerBean ownerBean) {
        this.f75794a = ownerBean;
    }

    public final Object call() {
        return u0.K1(this.f75794a);
    }
}
