package com.tplink.apps.feature.parentalcontrols.athome.view.insights;

import android.content.DialogInterface;

public final /* synthetic */ class n0 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AtHomeInsightsDetailFragment f36875a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f36876b;

    public /* synthetic */ n0(AtHomeInsightsDetailFragment atHomeInsightsDetailFragment, String str) {
        this.f36875a = atHomeInsightsDetailFragment;
        this.f36876b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f36875a.i3(this.f36876b, dialogInterface, i10);
    }
}
