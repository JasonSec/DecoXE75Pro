package com.tplink.tpm5.component.network.scaffold.viewmodel;

import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import ol.g;

public final /* synthetic */ class m1 implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s1 f75067a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ClientBean f75068b;

    public /* synthetic */ m1(s1 s1Var, ClientBean clientBean) {
        this.f75067a = s1Var;
        this.f75068b = clientBean;
    }

    public final void accept(Object obj) {
        this.f75067a.a3(this.f75068b, (Throwable) obj);
    }
}
