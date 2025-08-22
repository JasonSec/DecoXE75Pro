package com.tplink.apps.feature.parentalcontrols.onthego.view.filter;

import android.content.DialogInterface;

public final /* synthetic */ class x implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OnTheGoWhiteListActivity f37791a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f37792b;

    public /* synthetic */ x(OnTheGoWhiteListActivity onTheGoWhiteListActivity, String str) {
        this.f37791a = onTheGoWhiteListActivity;
        this.f37792b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f37791a.N2(this.f37792b, dialogInterface, i10);
    }
}
