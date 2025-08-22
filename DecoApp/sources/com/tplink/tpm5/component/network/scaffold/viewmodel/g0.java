package com.tplink.tpm5.component.network.scaffold.viewmodel;

import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import ol.g;

public final /* synthetic */ class g0 implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s1 f75039a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ClientBean f75040b;

    public /* synthetic */ g0(s1 s1Var, ClientBean clientBean) {
        this.f75039a = s1Var;
        this.f75040b = clientBean;
    }

    public final void accept(Object obj) {
        this.f75039a.c3(this.f75040b, (Throwable) obj);
    }
}
