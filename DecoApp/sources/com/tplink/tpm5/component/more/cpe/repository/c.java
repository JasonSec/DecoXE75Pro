package com.tplink.tpm5.component.more.cpe.repository;

import com.tplink.tpm5.component.more.cpe.repository.bo.NetworkSelection;
import ol.o;

public final /* synthetic */ class c implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ q f61996a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ NetworkSelection f61997b;

    public /* synthetic */ c(q qVar, NetworkSelection networkSelection) {
        this.f61996a = qVar;
        this.f61997b = networkSelection;
    }

    public final Object apply(Object obj) {
        return this.f61996a.D0(this.f61997b, (Boolean) obj);
    }
}
