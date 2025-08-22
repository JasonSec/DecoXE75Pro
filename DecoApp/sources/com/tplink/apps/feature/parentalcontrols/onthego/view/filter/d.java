package com.tplink.apps.feature.parentalcontrols.onthego.view.filter;

import android.content.DialogInterface;

public final /* synthetic */ class d implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OnTheGoBlockListFragment f37768a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f37769b;

    public /* synthetic */ d(OnTheGoBlockListFragment onTheGoBlockListFragment, String str) {
        this.f37768a = onTheGoBlockListFragment;
        this.f37769b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f37768a.l2(this.f37769b, dialogInterface, i10);
    }
}
