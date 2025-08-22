package com.tplink.apps.feature.security.homeshield.viewmodel;

import com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType;
import java.util.concurrent.Callable;

public final /* synthetic */ class g implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AntivirusAllowListViewModel f39550a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AntivirusSecurityType f39551b;

    public /* synthetic */ g(AntivirusAllowListViewModel antivirusAllowListViewModel, AntivirusSecurityType antivirusSecurityType) {
        this.f39550a = antivirusAllowListViewModel;
        this.f39551b = antivirusSecurityType;
    }

    public final Object call() {
        return this.f39550a.H(this.f39551b);
    }
}
