package com.tplink.apps.feature.parentalcontrols.onthego.view.filter;

import android.content.DialogInterface;

public final /* synthetic */ class q implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OnTheGoWhiteListActivity f37782a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f37783b;

    public /* synthetic */ q(OnTheGoWhiteListActivity onTheGoWhiteListActivity, String str) {
        this.f37782a = onTheGoWhiteListActivity;
        this.f37783b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f37782a.O2(this.f37783b, dialogInterface, i10);
    }
}
