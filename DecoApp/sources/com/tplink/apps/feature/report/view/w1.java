package com.tplink.apps.feature.report.view;

import android.content.DialogInterface;

public final /* synthetic */ class w1 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ HomeCareReportParentControlsFragment f38977a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f38978b;

    public /* synthetic */ w1(HomeCareReportParentControlsFragment homeCareReportParentControlsFragment, String str) {
        this.f38977a = homeCareReportParentControlsFragment;
        this.f38978b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f38977a.V2(this.f38978b, dialogInterface, i10);
    }
}
