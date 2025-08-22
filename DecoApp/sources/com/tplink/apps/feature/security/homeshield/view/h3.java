package com.tplink.apps.feature.security.homeshield.view;

import android.content.DialogInterface;

public final /* synthetic */ class h3 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AntivirusSecurityTypeActivity f39366a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f39367b;

    public /* synthetic */ h3(AntivirusSecurityTypeActivity antivirusSecurityTypeActivity, String str) {
        this.f39366a = antivirusSecurityTypeActivity;
        this.f39367b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f39366a.e3(this.f39367b, dialogInterface, i10);
    }
}
