package com.tplink.apps.feature.parentalcontrols.athome.view.filter;

import android.content.DialogInterface;

public final /* synthetic */ class i implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AtHomeBlockListFragment f36655a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f36656b;

    public /* synthetic */ i(AtHomeBlockListFragment atHomeBlockListFragment, String str) {
        this.f36655a = atHomeBlockListFragment;
        this.f36656b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f36655a.Z1(this.f36656b, dialogInterface, i10);
    }
}
