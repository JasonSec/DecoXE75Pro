package com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository;

import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareOwnerBean;
import io.reactivex.disposables.b;
import ol.g;

public final /* synthetic */ class q implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n0 f75623a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ HomeCareOwnerBean f75624b;

    public /* synthetic */ q(n0 n0Var, HomeCareOwnerBean homeCareOwnerBean) {
        this.f75623a = n0Var;
        this.f75624b = homeCareOwnerBean;
    }

    public final void accept(Object obj) {
        this.f75623a.E1(this.f75624b, (b) obj);
    }
}
