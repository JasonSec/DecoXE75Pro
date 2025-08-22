package com.tplink.apps.feature.report.view;

import android.view.View;
import com.tplink.design.bottomsheet.TPModalBottomSheet;

public final /* synthetic */ class q implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ HomeCareAviraReportActivity f38953a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f38954b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TPModalBottomSheet f38955c;

    public /* synthetic */ q(HomeCareAviraReportActivity homeCareAviraReportActivity, View view, TPModalBottomSheet tPModalBottomSheet) {
        this.f38953a = homeCareAviraReportActivity;
        this.f38954b = view;
        this.f38955c = tPModalBottomSheet;
    }

    public final void run() {
        this.f38953a.z3(this.f38954b, this.f38955c);
    }
}
