package com.tplink.apps.feature.report.view;

import android.content.DialogInterface;
import java.util.List;

public final /* synthetic */ class p1 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ HomeCareReportParentControlsFragment f38949a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f38950b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f38951c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ List f38952d;

    public /* synthetic */ p1(HomeCareReportParentControlsFragment homeCareReportParentControlsFragment, List list, String str, List list2) {
        this.f38949a = homeCareReportParentControlsFragment;
        this.f38950b = list;
        this.f38951c = str;
        this.f38952d = list2;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f38949a.Y2(this.f38950b, this.f38951c, this.f38952d, dialogInterface, i10);
    }
}
