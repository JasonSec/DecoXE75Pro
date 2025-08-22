package com.tplink.libtpinappmessaging.core.repository;

import ol.g;

public final /* synthetic */ class q implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IAMRepository f55509a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f55510b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f55511c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ boolean f55512d;

    public /* synthetic */ q(IAMRepository iAMRepository, String str, String str2, boolean z10) {
        this.f55509a = iAMRepository;
        this.f55510b = str;
        this.f55511c = str2;
        this.f55512d = z10;
    }

    public final void accept(Object obj) {
        this.f55509a.R4(this.f55510b, this.f55511c, this.f55512d, (Boolean) obj);
    }
}
