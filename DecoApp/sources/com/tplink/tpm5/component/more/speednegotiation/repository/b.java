package com.tplink.tpm5.component.more.speednegotiation.repository;

import com.tplink.tpm5.component.more.speednegotiation.repository.bo.SpeedNegotiationBean;
import java.util.concurrent.Callable;

public final /* synthetic */ class b implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f65221a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SpeedNegotiationBean f65222b;

    public /* synthetic */ b(e eVar, SpeedNegotiationBean speedNegotiationBean) {
        this.f65221a = eVar;
        this.f65222b = speedNegotiationBean;
    }

    public final Object call() {
        return this.f65221a.l(this.f65222b);
    }
}
