package com.tplink.apps.feature.security.homeshield.view;

import android.content.DialogInterface;
import com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType;

public final /* synthetic */ class f2 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AntivirusSecurityDetailActivity f39352a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AntivirusSecurityType f39353b;

    public /* synthetic */ f2(AntivirusSecurityDetailActivity antivirusSecurityDetailActivity, AntivirusSecurityType antivirusSecurityType) {
        this.f39352a = antivirusSecurityDetailActivity;
        this.f39353b = antivirusSecurityType;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f39352a.Y3(this.f39353b, dialogInterface, i10);
    }
}
