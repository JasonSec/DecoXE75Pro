package com.tplink.tpm5.component.more.voip.scaffold.repository;

import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.PhoneNumberAddResult;
import ol.o;

public final /* synthetic */ class x implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v0 f68902a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PhoneNumberBean f68903b;

    public /* synthetic */ x(v0 v0Var, PhoneNumberBean phoneNumberBean) {
        this.f68902a = v0Var;
        this.f68903b = phoneNumberBean;
    }

    public final Object apply(Object obj) {
        return this.f68902a.u0(this.f68903b, (PhoneNumberAddResult) obj);
    }
}
