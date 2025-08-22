package com.tplink.apps.feature.parentalcontrols.athome.view.filter;

import android.content.DialogInterface;

public final /* synthetic */ class l implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AtHomeBlockListFragment f36674a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f36675b;

    public /* synthetic */ l(AtHomeBlockListFragment atHomeBlockListFragment, String str) {
        this.f36674a = atHomeBlockListFragment;
        this.f36675b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f36674a.Y1(this.f36675b, dialogInterface, i10);
    }
}
