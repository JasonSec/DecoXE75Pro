package com.tplink.apps.feature.report.view;

import android.view.View;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import java.util.Calendar;
import java.util.Date;

public final /* synthetic */ class n implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ HomeCareAviraReportActivity f38935a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Date[] f38936b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Calendar f38937c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ TPModalBottomSheet f38938d;

    public /* synthetic */ n(HomeCareAviraReportActivity homeCareAviraReportActivity, Date[] dateArr, Calendar calendar, TPModalBottomSheet tPModalBottomSheet) {
        this.f38935a = homeCareAviraReportActivity;
        this.f38936b = dateArr;
        this.f38937c = calendar;
        this.f38938d = tPModalBottomSheet;
    }

    public final void onClick(View view) {
        this.f38935a.j3(this.f38936b, this.f38937c, this.f38938d, view);
    }
}
