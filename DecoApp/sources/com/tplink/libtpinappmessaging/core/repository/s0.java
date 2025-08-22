package com.tplink.libtpinappmessaging.core.repository;

import ol.g;
import retrofit2.s;

public final /* synthetic */ class s0 implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IAMRepository f55521a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f55522b;

    public /* synthetic */ s0(IAMRepository iAMRepository, String str) {
        this.f55521a = iAMRepository;
        this.f55522b = str;
    }

    public final void accept(Object obj) {
        this.f55521a.A5(this.f55522b, (s) obj);
    }
}
