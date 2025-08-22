package com.tplink.tpm5.component.more.report.tm.view;

import android.view.View;
import gk.qq;

public final /* synthetic */ class j implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TMMonthlyReportActivity f64579a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ qq f64580b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f64581c;

    public /* synthetic */ j(TMMonthlyReportActivity tMMonthlyReportActivity, qq qqVar, String str) {
        this.f64579a = tMMonthlyReportActivity;
        this.f64580b = qqVar;
        this.f64581c = str;
    }

    public final void onClick(View view) {
        this.f64579a.Q2(this.f64580b, this.f64581c, view);
    }
}
