package com.tplink.libtpinappmessaging.core.repository;

import ol.o;

public final /* synthetic */ class s implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IAMRepository f55517a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f55518b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f55519c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f55520d;

    public /* synthetic */ s(IAMRepository iAMRepository, String str, String str2, int i10) {
        this.f55517a = iAMRepository;
        this.f55518b = str;
        this.f55519c = str2;
        this.f55520d = i10;
    }

    public final Object apply(Object obj) {
        return this.f55517a.O4(this.f55518b, this.f55519c, this.f55520d, (Boolean) obj);
    }
}
