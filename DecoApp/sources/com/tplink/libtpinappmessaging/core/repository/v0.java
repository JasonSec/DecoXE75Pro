package com.tplink.libtpinappmessaging.core.repository;

import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.TokenInfo;
import ol.o;

public final /* synthetic */ class v0 implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IAMRepository f55533a;

    public /* synthetic */ v0(IAMRepository iAMRepository) {
        this.f55533a = iAMRepository;
    }

    public final Object apply(Object obj) {
        return this.f55533a.c5((TokenInfo) obj);
    }
}
