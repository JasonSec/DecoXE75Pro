package com.tplink.libtpinappmessaging.core.repository;

import ol.o;

public final /* synthetic */ class m0 implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IAMRepository f55496a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f55497b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f55498c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f55499d;

    public /* synthetic */ m0(IAMRepository iAMRepository, String str, long j10, int i10) {
        this.f55496a = iAMRepository;
        this.f55497b = str;
        this.f55498c = j10;
        this.f55499d = i10;
    }

    public final Object apply(Object obj) {
        return this.f55496a.h5(this.f55497b, this.f55498c, this.f55499d, (Boolean) obj);
    }
}
