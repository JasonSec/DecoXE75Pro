package com.tplink.libtpinappmessaging.core.repository;

import ol.o;

public final /* synthetic */ class o0 implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IAMRepository f55503a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f55504b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f55505c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ boolean f55506d;

    public /* synthetic */ o0(IAMRepository iAMRepository, String str, String str2, boolean z10) {
        this.f55503a = iAMRepository;
        this.f55504b = str;
        this.f55505c = str2;
        this.f55506d = z10;
    }

    public final Object apply(Object obj) {
        return this.f55503a.T4(this.f55504b, this.f55505c, this.f55506d, (Boolean) obj);
    }
}
