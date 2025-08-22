package com.tplink.apps.feature.security.homeshield.viewmodel;

import com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType;
import java.util.concurrent.Callable;

public final /* synthetic */ class a implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AntivirusSecurityType f39534a;

    public /* synthetic */ a(AntivirusSecurityType antivirusSecurityType) {
        this.f39534a = antivirusSecurityType;
    }

    public final Object call() {
        return AntivirusAllowListViewModel.I(this.f39534a);
    }
}
