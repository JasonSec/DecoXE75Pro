package com.tplink.apps.feature.parentalcontrols.athome.view.filter;

import android.content.DialogInterface;

public final /* synthetic */ class z implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AtHomeWhiteListFragment f36697a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f36698b;

    public /* synthetic */ z(AtHomeWhiteListFragment atHomeWhiteListFragment, String str) {
        this.f36697a = atHomeWhiteListFragment;
        this.f36698b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f36697a.V1(this.f36698b, dialogInterface, i10);
    }
}
