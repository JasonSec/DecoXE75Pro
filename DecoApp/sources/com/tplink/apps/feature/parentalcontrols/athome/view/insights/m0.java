package com.tplink.apps.feature.parentalcontrols.athome.view.insights;

import android.content.DialogInterface;

public final /* synthetic */ class m0 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AtHomeInsightsDetailFragment f36868a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f36869b;

    public /* synthetic */ m0(AtHomeInsightsDetailFragment atHomeInsightsDetailFragment, String str) {
        this.f36868a = atHomeInsightsDetailFragment;
        this.f36869b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f36868a.h3(this.f36869b, dialogInterface, i10);
    }
}
