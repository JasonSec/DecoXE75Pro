package com.tplink.tpm5.component.more.voip.scaffold.repository;

import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params.NumberParams;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.NumberRemoveResult;
import ol.o;

public final /* synthetic */ class d implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p f68790a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ NumberParams f68791b;

    public /* synthetic */ d(p pVar, NumberParams numberParams) {
        this.f68790a = pVar;
        this.f68791b = numberParams;
    }

    public final Object apply(Object obj) {
        return this.f68790a.S(this.f68791b, (NumberRemoveResult) obj);
    }
}
