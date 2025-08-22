package com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.appblock;

import android.content.DialogInterface;

public final /* synthetic */ class e0 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DpiWebFilterFragment f36345a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f36346b;

    public /* synthetic */ e0(DpiWebFilterFragment dpiWebFilterFragment, String str) {
        this.f36345a = dpiWebFilterFragment;
        this.f36346b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f36345a.y2(this.f36346b, dialogInterface, i10);
    }
}
