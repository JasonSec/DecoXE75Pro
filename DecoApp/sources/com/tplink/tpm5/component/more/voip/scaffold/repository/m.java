package com.tplink.tpm5.component.more.voip.scaffold.repository;

import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params.NumberParams;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.NumberIdResult;
import ol.o;

public final /* synthetic */ class m implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p f68845a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ NumberParams f68846b;

    public /* synthetic */ m(p pVar, NumberParams numberParams) {
        this.f68845a = pVar;
        this.f68846b = numberParams;
    }

    public final Object apply(Object obj) {
        return this.f68845a.J(this.f68846b, (NumberIdResult) obj);
    }
}
