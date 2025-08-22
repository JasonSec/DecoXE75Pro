package com.tplink.tpm5.component.network.client.repository;

import com.tplink.tpm5.component.network.client.repository.bo.params.ClientAccessSetParams;
import com.tplink.tpm5.component.network.message.repository.p;
import ol.a;

public final /* synthetic */ class v implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k0 f72540a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ClientAccessSetParams f72541b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f72542c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ p f72543d;

    public /* synthetic */ v(k0 k0Var, ClientAccessSetParams clientAccessSetParams, String str, p pVar) {
        this.f72540a = k0Var;
        this.f72541b = clientAccessSetParams;
        this.f72542c = str;
        this.f72543d = pVar;
    }

    public final void run() {
        this.f72540a.J1(this.f72541b, this.f72542c, this.f72543d);
    }
}
