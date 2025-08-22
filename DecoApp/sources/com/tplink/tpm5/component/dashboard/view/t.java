package com.tplink.tpm5.component.dashboard.view;

import android.content.DialogInterface;
import android.os.Bundle;

public final /* synthetic */ class t implements DialogInterface.OnDismissListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DashboardFragment f60890a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f60891b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f60892c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Bundle f60893d;

    public /* synthetic */ t(DashboardFragment dashboardFragment, String str, String str2, Bundle bundle) {
        this.f60890a = dashboardFragment;
        this.f60891b = str;
        this.f60892c = str2;
        this.f60893d = bundle;
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        this.f60890a.x2(this.f60891b, this.f60892c, this.f60893d, dialogInterface);
    }
}
