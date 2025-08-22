package com.tplink.apps.feature.parentalcontrols.athome.view.filter;

import android.content.DialogInterface;

public final /* synthetic */ class y implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AtHomeWhiteListFragment f36695a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f36696b;

    public /* synthetic */ y(AtHomeWhiteListFragment atHomeWhiteListFragment, String str) {
        this.f36695a = atHomeWhiteListFragment;
        this.f36696b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f36695a.U1(this.f36696b, dialogInterface, i10);
    }
}
