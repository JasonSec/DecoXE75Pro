package com.tplink.libtpinappmessaging.core.repository;

import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.TokenInfo;
import ol.g;

public final /* synthetic */ class r0 implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IAMRepository f55516a;

    public /* synthetic */ r0(IAMRepository iAMRepository) {
        this.f55516a = iAMRepository;
    }

    public final void accept(Object obj) {
        this.f55516a.d5((TokenInfo) obj);
    }
}
