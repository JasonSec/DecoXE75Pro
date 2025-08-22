package com.tplink.apps.feature.security.homeshield.view;

import android.content.DialogInterface;

public final /* synthetic */ class q3 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AntivirusSecurityTypeActivity f39428a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f39429b;

    public /* synthetic */ q3(AntivirusSecurityTypeActivity antivirusSecurityTypeActivity, String str) {
        this.f39428a = antivirusSecurityTypeActivity;
        this.f39429b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f39428a.b3(this.f39429b, dialogInterface, i10);
    }
}
