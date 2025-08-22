package com.tplink.apps.feature.security.homeshield.viewmodel;

import java.util.concurrent.Callable;

public final /* synthetic */ class n0 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AntivirusSecurityViewModel f39575a;

    public /* synthetic */ n0(AntivirusSecurityViewModel antivirusSecurityViewModel) {
        this.f39575a = antivirusSecurityViewModel;
    }

    public final Object call() {
        return Boolean.valueOf(this.f39575a.o0());
    }
}
