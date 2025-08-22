package com.tplink.tpm5.component.network.qos.viewmodel;

import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import ol.a;

public final /* synthetic */ class l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o f74682a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ClientBean f74683b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f74684c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f74685d;

    public /* synthetic */ l(o oVar, ClientBean clientBean, int i10, int i11) {
        this.f74682a = oVar;
        this.f74683b = clientBean;
        this.f74684c = i10;
        this.f74685d = i11;
    }

    public final void run() {
        this.f74682a.D(this.f74683b, this.f74684c, this.f74685d);
    }
}
