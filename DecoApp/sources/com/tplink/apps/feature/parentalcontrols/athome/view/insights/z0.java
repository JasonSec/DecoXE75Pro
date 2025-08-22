package com.tplink.apps.feature.parentalcontrols.athome.view.insights;

import android.content.DialogInterface;

public final /* synthetic */ class z0 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AtHomeInsightsModeFragment f36954a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f36955b;

    public /* synthetic */ z0(AtHomeInsightsModeFragment atHomeInsightsModeFragment, String str) {
        this.f36954a = atHomeInsightsModeFragment;
        this.f36955b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f36954a.E4(this.f36955b, dialogInterface, i10);
    }
}
