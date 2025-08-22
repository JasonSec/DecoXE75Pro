package com.tplink.apps.feature.parentalcontrols.onthego.view;

import android.content.DialogInterface;

public final /* synthetic */ class l implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OnTheGoProfileFragment f37847a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f37848b;

    public /* synthetic */ l(OnTheGoProfileFragment onTheGoProfileFragment, String str) {
        this.f37847a = onTheGoProfileFragment;
        this.f37848b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f37847a.v2(this.f37848b, dialogInterface, i10);
    }
}
