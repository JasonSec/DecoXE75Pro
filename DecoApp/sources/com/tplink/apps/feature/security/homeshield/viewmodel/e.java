package com.tplink.apps.feature.security.homeshield.viewmodel;

import androidx.lifecycle.g0;
import com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType;
import com.tplink.apps.data.security.homeshield.model.AntivirusWhitelist;

public final /* synthetic */ class e implements g0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AntivirusAllowListViewModel f39545a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AntivirusSecurityType f39546b;

    public /* synthetic */ e(AntivirusAllowListViewModel antivirusAllowListViewModel, AntivirusSecurityType antivirusSecurityType) {
        this.f39545a = antivirusAllowListViewModel;
        this.f39546b = antivirusSecurityType;
    }

    public final void a(Object obj) {
        this.f39545a.K(this.f39546b, (AntivirusWhitelist) obj);
    }
}
