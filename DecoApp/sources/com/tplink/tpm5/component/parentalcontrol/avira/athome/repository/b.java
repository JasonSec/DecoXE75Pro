package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository;

import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.OwnerBean;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result.OwnerAddResult;
import ol.g;

public final /* synthetic */ class b implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ u0 f75358a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OwnerBean f75359b;

    public /* synthetic */ b(u0 u0Var, OwnerBean ownerBean) {
        this.f75358a = u0Var;
        this.f75359b = ownerBean;
    }

    public final void accept(Object obj) {
        this.f75358a.E1(this.f75359b, (OwnerAddResult) obj);
    }
}
