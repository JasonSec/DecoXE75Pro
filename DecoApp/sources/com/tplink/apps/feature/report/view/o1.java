package com.tplink.apps.feature.report.view;

import android.content.DialogInterface;

public final /* synthetic */ class o1 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ HomeCareReportParentControlsFragment f38944a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f38945b;

    public /* synthetic */ o1(HomeCareReportParentControlsFragment homeCareReportParentControlsFragment, String str) {
        this.f38944a = homeCareReportParentControlsFragment;
        this.f38945b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f38944a.X2(this.f38945b, dialogInterface, i10);
    }
}
