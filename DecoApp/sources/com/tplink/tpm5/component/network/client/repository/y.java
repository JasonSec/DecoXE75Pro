package com.tplink.tpm5.component.network.client.repository;

import com.tplink.tpm5.component.network.client.repository.bo.params.ClientAccessSetParams;
import com.tplink.tpm5.component.network.message.repository.p;
import ol.a;

public final /* synthetic */ class y implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p f72546a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f72547b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ClientAccessSetParams f72548c;

    public /* synthetic */ y(p pVar, String str, ClientAccessSetParams clientAccessSetParams) {
        this.f72546a = pVar;
        this.f72547b = str;
        this.f72548c = clientAccessSetParams;
    }

    public final void run() {
        this.f72546a.o0(xd.a.e(this.f72547b), this.f72548c.isEnable(), false);
    }
}
