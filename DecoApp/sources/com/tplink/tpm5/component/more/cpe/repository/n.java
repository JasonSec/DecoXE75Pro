package com.tplink.tpm5.component.more.cpe.repository;

import com.tplink.tpm5.component.more.cpe.repository.bo.CpeInternetInfoBean;
import java.util.concurrent.Callable;

public final /* synthetic */ class n implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ q f62014a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CpeInternetInfoBean f62015b;

    public /* synthetic */ n(q qVar, CpeInternetInfoBean cpeInternetInfoBean) {
        this.f62014a = qVar;
        this.f62015b = cpeInternetInfoBean;
    }

    public final Object call() {
        return this.f62014a.A0(this.f62015b);
    }
}
