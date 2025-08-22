package com.tplink.tpm5.component.parentalcontrol.tm.repository;

import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import java.util.concurrent.Callable;

public final /* synthetic */ class y implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OwnerBean f75885a;

    public /* synthetic */ y(OwnerBean ownerBean) {
        this.f75885a = ownerBean;
    }

    public final Object call() {
        return u0.y1(this.f75885a);
    }
}
