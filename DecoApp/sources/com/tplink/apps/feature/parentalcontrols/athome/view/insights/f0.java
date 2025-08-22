package com.tplink.apps.feature.parentalcontrols.athome.view.insights;

import android.content.DialogInterface;

public final /* synthetic */ class f0 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AtHomeInsightsDetailFragment f36821a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f36822b;

    public /* synthetic */ f0(AtHomeInsightsDetailFragment atHomeInsightsDetailFragment, String str) {
        this.f36821a = atHomeInsightsDetailFragment;
        this.f36822b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f36821a.g3(this.f36822b, dialogInterface, i10);
    }
}
