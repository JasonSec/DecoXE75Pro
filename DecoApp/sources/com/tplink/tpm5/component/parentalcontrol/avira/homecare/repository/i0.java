package com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository;

import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareOwnerBean;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.result.HomeCareOwnerAddResult;
import ol.g;

public final /* synthetic */ class i0 implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n0 f75579a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ HomeCareOwnerBean f75580b;

    public /* synthetic */ i0(n0 n0Var, HomeCareOwnerBean homeCareOwnerBean) {
        this.f75579a = n0Var;
        this.f75580b = homeCareOwnerBean;
    }

    public final void accept(Object obj) {
        this.f75579a.c1(this.f75580b, (HomeCareOwnerAddResult) obj);
    }
}
