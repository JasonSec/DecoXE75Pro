package com.tplink.apps.feature.parentalcontrols.athome.view.insights;

import android.content.DialogInterface;

public final /* synthetic */ class u0 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AtHomeInsightsDetailFragment f36926a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f36927b;

    public /* synthetic */ u0(AtHomeInsightsDetailFragment atHomeInsightsDetailFragment, String str) {
        this.f36926a = atHomeInsightsDetailFragment;
        this.f36927b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f36926a.o3(this.f36927b, dialogInterface, i10);
    }
}
