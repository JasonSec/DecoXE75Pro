package com.tplink.apps.feature.security.homeshield.viewmodel;

import com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType;
import ol.o;

public final /* synthetic */ class c implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AntivirusAllowListViewModel f39540a;

    public /* synthetic */ c(AntivirusAllowListViewModel antivirusAllowListViewModel) {
        this.f39540a = antivirusAllowListViewModel;
    }

    public final Object apply(Object obj) {
        return this.f39540a.J((AntivirusSecurityType) obj);
    }
}
