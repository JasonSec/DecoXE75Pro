package com.tplink.libtpinappmessaging.core.repository;

import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask;
import ol.g;

public final /* synthetic */ class v implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IAMRepository f55532a;

    public /* synthetic */ v(IAMRepository iAMRepository) {
        this.f55532a = iAMRepository;
    }

    public final void accept(Object obj) {
        this.f55532a.y5((HitTask) obj);
    }
}
