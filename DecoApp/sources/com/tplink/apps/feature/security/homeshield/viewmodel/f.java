package com.tplink.apps.feature.security.homeshield.viewmodel;

import com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType;
import ol.a;

public final /* synthetic */ class f implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AntivirusAllowListViewModel f39547a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AntivirusSecurityType f39548b;

    public /* synthetic */ f(AntivirusAllowListViewModel antivirusAllowListViewModel, AntivirusSecurityType antivirusSecurityType) {
        this.f39547a = antivirusAllowListViewModel;
        this.f39548b = antivirusSecurityType;
    }

    public final void run() {
        this.f39547a.L(this.f39548b);
    }
}
