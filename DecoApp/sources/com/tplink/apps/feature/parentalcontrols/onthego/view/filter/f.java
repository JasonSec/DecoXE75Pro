package com.tplink.apps.feature.parentalcontrols.onthego.view.filter;

import android.content.DialogInterface;

public final /* synthetic */ class f implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OnTheGoBlockListFragment f37772a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f37773b;

    public /* synthetic */ f(OnTheGoBlockListFragment onTheGoBlockListFragment, String str) {
        this.f37772a = onTheGoBlockListFragment;
        this.f37773b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f37772a.m2(this.f37773b, dialogInterface, i10);
    }
}
