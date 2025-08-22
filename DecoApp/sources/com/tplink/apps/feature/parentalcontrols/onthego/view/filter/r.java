package com.tplink.apps.feature.parentalcontrols.onthego.view.filter;

import android.content.DialogInterface;

public final /* synthetic */ class r implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OnTheGoWhiteListActivity f37784a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f37785b;

    public /* synthetic */ r(OnTheGoWhiteListActivity onTheGoWhiteListActivity, String str) {
        this.f37784a = onTheGoWhiteListActivity;
        this.f37785b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f37784a.P2(this.f37785b, dialogInterface, i10);
    }
}
