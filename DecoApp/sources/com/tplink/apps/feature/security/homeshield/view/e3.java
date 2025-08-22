package com.tplink.apps.feature.security.homeshield.view;

import android.content.DialogInterface;

public final /* synthetic */ class e3 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AntivirusSecurityTypeActivity f39346a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f39347b;

    public /* synthetic */ e3(AntivirusSecurityTypeActivity antivirusSecurityTypeActivity, String str) {
        this.f39346a = antivirusSecurityTypeActivity;
        this.f39347b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f39346a.g3(this.f39347b, dialogInterface, i10);
    }
}
