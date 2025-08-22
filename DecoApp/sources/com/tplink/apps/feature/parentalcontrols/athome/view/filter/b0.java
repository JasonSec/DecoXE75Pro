package com.tplink.apps.feature.parentalcontrols.athome.view.filter;

import android.content.DialogInterface;

public final /* synthetic */ class b0 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AtHomeWhiteListFragment f36643a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f36644b;

    public /* synthetic */ b0(AtHomeWhiteListFragment atHomeWhiteListFragment, String str) {
        this.f36643a = atHomeWhiteListFragment;
        this.f36644b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f36643a.W1(this.f36644b, dialogInterface, i10);
    }
}
