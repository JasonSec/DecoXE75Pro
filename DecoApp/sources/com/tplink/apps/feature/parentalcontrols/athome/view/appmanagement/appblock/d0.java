package com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.appblock;

import android.content.DialogInterface;

public final /* synthetic */ class d0 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DpiWebFilterFragment f36342a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f36343b;

    public /* synthetic */ d0(DpiWebFilterFragment dpiWebFilterFragment, String str) {
        this.f36342a = dpiWebFilterFragment;
        this.f36343b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f36342a.z2(this.f36343b, dialogInterface, i10);
    }
}
