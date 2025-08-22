package com.tplink.tpm5.component.network.scaffold.viewmodel;

import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import ol.g;

public final /* synthetic */ class u implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s1 f75132a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ClientBean f75133b;

    public /* synthetic */ u(s1 s1Var, ClientBean clientBean) {
        this.f75132a = s1Var;
        this.f75133b = clientBean;
    }

    public final void accept(Object obj) {
        this.f75132a.L2(this.f75133b, (Throwable) obj);
    }
}
