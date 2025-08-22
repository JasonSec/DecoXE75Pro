package com.tplink.tpm5.component.more.clientisolation.repository;

import com.tplink.tpm5.component.more.clientisolation.repository.bo.ClientIsolationBean;
import ol.o;

public final /* synthetic */ class b implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f61863a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ClientIsolationBean f61864b;

    public /* synthetic */ b(d dVar, ClientIsolationBean clientIsolationBean) {
        this.f61863a = dVar;
        this.f61864b = clientIsolationBean;
    }

    public final Object apply(Object obj) {
        return this.f61863a.m(this.f61864b, (Boolean) obj);
    }
}
