package com.tplink.nbu;

import com.tplink.cloud.bean.webservice.result.AppServiceUrlListResult;
import mb.d;
import ol.o;

public final /* synthetic */ class b implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f57362a;

    public /* synthetic */ b(d dVar) {
        this.f57362a = dVar;
    }

    public final Object apply(Object obj) {
        return Boolean.valueOf(AbstractNbuCloudRepository.r2(this.f57362a, (AppServiceUrlListResult) obj));
    }
}
