package com.tplink.apps.feature.security.homeshield.view;

import com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType;
import com.tplink.apps.feature.security.homeshield.view.FSecurePrivacyPolicyFragment;

public final /* synthetic */ class m0 implements FSecurePrivacyPolicyFragment.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AntivirusScanScaffoldFragment f39389a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AntivirusSecurityType f39390b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f39391c;

    public /* synthetic */ m0(AntivirusScanScaffoldFragment antivirusScanScaffoldFragment, AntivirusSecurityType antivirusSecurityType, String str) {
        this.f39389a = antivirusScanScaffoldFragment;
        this.f39390b = antivirusSecurityType;
        this.f39391c = str;
    }

    public final void a(boolean z10) {
        this.f39389a.H3(this.f39390b, this.f39391c, z10);
    }
}
