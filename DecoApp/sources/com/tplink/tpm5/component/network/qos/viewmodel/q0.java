package com.tplink.tpm5.component.network.qos.viewmodel;

import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import ol.g;

public final /* synthetic */ class q0 implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ w0 f74707a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ClientBean f74708b;

    public /* synthetic */ q0(w0 w0Var, ClientBean clientBean) {
        this.f74707a = w0Var;
        this.f74708b = clientBean;
    }

    public final void accept(Object obj) {
        this.f74707a.S(this.f74708b, (Throwable) obj);
    }
}
