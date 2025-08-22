package com.tplink.apps.feature.report.view;

import android.content.DialogInterface;

public final /* synthetic */ class t1 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ HomeCareReportParentControlsFragment f38967a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f38968b;

    public /* synthetic */ t1(HomeCareReportParentControlsFragment homeCareReportParentControlsFragment, String str) {
        this.f38967a = homeCareReportParentControlsFragment;
        this.f38968b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f38967a.U2(this.f38968b, dialogInterface, i10);
    }
}
