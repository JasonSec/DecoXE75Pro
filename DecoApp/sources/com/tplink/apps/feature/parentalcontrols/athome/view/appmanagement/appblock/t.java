package com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.appblock;

import android.content.DialogInterface;

public final /* synthetic */ class t implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DpiWebFilterFragment f36368a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f36369b;

    public /* synthetic */ t(DpiWebFilterFragment dpiWebFilterFragment, String str) {
        this.f36368a = dpiWebFilterFragment;
        this.f36369b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f36368a.x2(this.f36369b, dialogInterface, i10);
    }
}
