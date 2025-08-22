package com.tplink.tpm5.component.network.scaffold.viewmodel;

import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import ol.g;

public final /* synthetic */ class s implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s1 f75091a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ClientBean f75092b;

    public /* synthetic */ s(s1 s1Var, ClientBean clientBean) {
        this.f75091a = s1Var;
        this.f75092b = clientBean;
    }

    public final void accept(Object obj) {
        this.f75091a.e3(this.f75092b, (Throwable) obj);
    }
}
