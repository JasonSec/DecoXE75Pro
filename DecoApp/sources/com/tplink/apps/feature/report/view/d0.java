package com.tplink.apps.feature.report.view;

import android.view.MotionEvent;
import android.view.View;
import com.tplink.apps.design.chart.BarChart;

public final /* synthetic */ class d0 implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ HomeCareReportAntivirusFragment f38896a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BarChart f38897b;

    public /* synthetic */ d0(HomeCareReportAntivirusFragment homeCareReportAntivirusFragment, BarChart barChart) {
        this.f38896a = homeCareReportAntivirusFragment;
        this.f38897b = barChart;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f38896a.m2(this.f38897b, view, motionEvent);
    }
}
