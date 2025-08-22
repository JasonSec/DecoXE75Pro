package com.tplink.tpm5.component.network.qos.viewmodel;

import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import ol.g;

public final /* synthetic */ class s0 implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ w0 f74711a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ClientBean f74712b;

    public /* synthetic */ s0(w0 w0Var, ClientBean clientBean) {
        this.f74711a = w0Var;
        this.f74712b = clientBean;
    }

    public final void accept(Object obj) {
        this.f74711a.c0(this.f74712b, (Throwable) obj);
    }
}
