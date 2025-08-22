package com.tplink.apps.feature.parentalcontrols.onthego.view.filter;

import android.content.DialogInterface;

public final /* synthetic */ class e implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OnTheGoBlockListFragment f37770a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f37771b;

    public /* synthetic */ e(OnTheGoBlockListFragment onTheGoBlockListFragment, String str) {
        this.f37770a = onTheGoBlockListFragment;
        this.f37771b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f37770a.Z1(this.f37771b, dialogInterface, i10);
    }
}
