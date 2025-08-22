package com.tplink.tpm5.component.more.voip.scaffold.repository;

import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.CallLogRemoveResult;
import java.util.List;
import ol.o;

public final /* synthetic */ class f implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p f68800a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f68801b;

    public /* synthetic */ f(p pVar, List list) {
        this.f68800a = pVar;
        this.f68801b = list;
    }

    public final Object apply(Object obj) {
        return this.f68800a.U(this.f68801b, (CallLogRemoveResult) obj);
    }
}
