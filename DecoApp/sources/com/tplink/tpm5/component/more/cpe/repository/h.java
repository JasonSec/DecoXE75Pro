package com.tplink.tpm5.component.more.cpe.repository;

import com.tplink.tpm5.component.more.cpe.repository.bo.params.CpeProfileRemoveParams;
import ol.o;

public final /* synthetic */ class h implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ q f62003a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CpeProfileRemoveParams f62004b;

    public /* synthetic */ h(q qVar, CpeProfileRemoveParams cpeProfileRemoveParams) {
        this.f62003a = qVar;
        this.f62004b = cpeProfileRemoveParams;
    }

    public final Object apply(Object obj) {
        return this.f62003a.w0(this.f62004b, (Boolean) obj);
    }
}
