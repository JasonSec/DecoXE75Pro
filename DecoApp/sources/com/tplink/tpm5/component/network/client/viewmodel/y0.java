package com.tplink.tpm5.component.network.client.viewmodel;

import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import ol.g;

public final /* synthetic */ class y0 implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i1 f73163a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ClientBean f73164b;

    public /* synthetic */ y0(i1 i1Var, ClientBean clientBean) {
        this.f73163a = i1Var;
        this.f73164b = clientBean;
    }

    public final void accept(Object obj) {
        this.f73163a.L0(this.f73164b, (Throwable) obj);
    }
}
