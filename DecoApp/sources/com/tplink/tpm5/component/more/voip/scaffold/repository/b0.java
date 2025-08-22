package com.tplink.tpm5.component.more.voip.scaffold.repository;

import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.ContactBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.ContactAddResult;
import ol.o;

public final /* synthetic */ class b0 implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v0 f68774a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ContactBean f68775b;

    public /* synthetic */ b0(v0 v0Var, ContactBean contactBean) {
        this.f68774a = v0Var;
        this.f68775b = contactBean;
    }

    public final Object apply(Object obj) {
        return this.f68774a.t0(this.f68775b, (ContactAddResult) obj);
    }
}
