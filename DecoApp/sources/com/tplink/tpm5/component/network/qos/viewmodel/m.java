package com.tplink.tpm5.component.network.qos.viewmodel;

import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import ol.g;

public final /* synthetic */ class m implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o f74687a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ClientBean f74688b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f74689c;

    public /* synthetic */ m(o oVar, ClientBean clientBean, int i10) {
        this.f74687a = oVar;
        this.f74688b = clientBean;
        this.f74689c = i10;
    }

    public final void accept(Object obj) {
        this.f74687a.E(this.f74688b, this.f74689c, (Throwable) obj);
    }
}
