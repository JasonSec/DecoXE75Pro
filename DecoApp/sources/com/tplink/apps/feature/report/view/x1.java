package com.tplink.apps.feature.report.view;

import android.content.DialogInterface;
import java.util.List;

public final /* synthetic */ class x1 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ HomeCareReportParentControlsFragment f38983a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f38984b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f38985c;

    public /* synthetic */ x1(HomeCareReportParentControlsFragment homeCareReportParentControlsFragment, List list, String str) {
        this.f38983a = homeCareReportParentControlsFragment;
        this.f38984b = list;
        this.f38985c = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f38983a.W2(this.f38984b, this.f38985c, dialogInterface, i10);
    }
}
