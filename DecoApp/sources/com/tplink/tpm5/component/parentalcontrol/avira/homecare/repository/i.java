package com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository;

import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareOwnerBean;
import io.reactivex.disposables.b;
import ol.g;

public final /* synthetic */ class i implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n0 f75577a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ HomeCareOwnerBean f75578b;

    public /* synthetic */ i(n0 n0Var, HomeCareOwnerBean homeCareOwnerBean) {
        this.f75577a = n0Var;
        this.f75578b = homeCareOwnerBean;
    }

    public final void accept(Object obj) {
        this.f75577a.w1(this.f75578b, (b) obj);
    }
}
