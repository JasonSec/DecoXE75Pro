package com.tplink.tpm5.component.more.cpe.viewmodel;

import com.tplink.tpm5.component.more.cpe.repository.bo.CpeProfileBean;
import com.tplink.tpm5.component.more.cpe.repository.bo.results.CpeProfileAddResult;
import ol.g;

public final /* synthetic */ class q1 implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ x1 f62262a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CpeProfileBean f62263b;

    public /* synthetic */ q1(x1 x1Var, CpeProfileBean cpeProfileBean) {
        this.f62262a = x1Var;
        this.f62263b = cpeProfileBean;
    }

    public final void accept(Object obj) {
        this.f62262a.x(this.f62263b, (CpeProfileAddResult) obj);
    }
}
