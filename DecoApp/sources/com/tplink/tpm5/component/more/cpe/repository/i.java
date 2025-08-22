package com.tplink.tpm5.component.more.cpe.repository;

import com.tplink.tpm5.component.more.cpe.repository.bo.CpeProfileBean;
import com.tplink.tpm5.component.more.cpe.repository.bo.results.CpeProfileAddResult;
import ol.o;

public final /* synthetic */ class i implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ q f62005a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CpeProfileBean f62006b;

    public /* synthetic */ i(q qVar, CpeProfileBean cpeProfileBean) {
        this.f62005a = qVar;
        this.f62006b = cpeProfileBean;
    }

    public final Object apply(Object obj) {
        return this.f62005a.p0(this.f62006b, (CpeProfileAddResult) obj);
    }
}
