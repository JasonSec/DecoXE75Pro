package com.tplink.apps.feature.parentalcontrols.athome.view.insights;

import android.content.DialogInterface;

public final /* synthetic */ class v0 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AtHomeInsightsDetailFragment f36932a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f36933b;

    public /* synthetic */ v0(AtHomeInsightsDetailFragment atHomeInsightsDetailFragment, String str) {
        this.f36932a = atHomeInsightsDetailFragment;
        this.f36933b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f36932a.p3(this.f36933b, dialogInterface, i10);
    }
}
