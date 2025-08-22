package com.tplink.libtpinappmessaging.core.repository;

import ol.o;

public final /* synthetic */ class y implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IAMRepository f55536a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f55537b;

    public /* synthetic */ y(IAMRepository iAMRepository, String str) {
        this.f55536a = iAMRepository;
        this.f55537b = str;
    }

    public final Object apply(Object obj) {
        return this.f55536a.X4(this.f55537b, (Boolean) obj);
    }
}
