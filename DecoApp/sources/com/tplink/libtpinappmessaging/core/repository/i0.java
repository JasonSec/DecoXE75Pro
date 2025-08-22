package com.tplink.libtpinappmessaging.core.repository;

import java.util.List;
import ol.o;

public final /* synthetic */ class i0 implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IAMRepository f55489a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f55490b;

    public /* synthetic */ i0(IAMRepository iAMRepository, List list) {
        this.f55489a = iAMRepository;
        this.f55490b = list;
    }

    public final Object apply(Object obj) {
        return this.f55489a.a5(this.f55490b, (Boolean) obj);
    }
}
