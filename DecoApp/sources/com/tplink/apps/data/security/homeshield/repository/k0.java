package com.tplink.apps.data.security.homeshield.repository;

import gm.l;
import ol.r;

public final /* synthetic */ class k0 implements r {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l f29145a;

    public /* synthetic */ k0(l lVar) {
        this.f29145a = lVar;
    }

    public final boolean test(Object obj) {
        return AntivirusIntegratedCloudRepository$getSecurityEvents$2.c(this.f29145a, obj);
    }
}
