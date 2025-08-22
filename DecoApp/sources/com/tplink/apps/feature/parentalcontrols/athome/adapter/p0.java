package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.content.Context;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.a;
import com.tplink.apps.feature.parentalcontrols.athome.bean.c;
import com.tplink.design.picker.TPTimePeriodPickerView;

public final /* synthetic */ class p0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s0 f35957a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTimePeriodPickerView f35958b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f35959c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ c f35960d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ a.C0329a f35961e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Context f35962f;

    public /* synthetic */ p0(s0 s0Var, TPTimePeriodPickerView tPTimePeriodPickerView, int i10, c cVar, a.C0329a aVar, Context context) {
        this.f35957a = s0Var;
        this.f35958b = tPTimePeriodPickerView;
        this.f35959c = i10;
        this.f35960d = cVar;
        this.f35961e = aVar;
        this.f35962f = context;
    }

    public final void run() {
        this.f35957a.P(this.f35958b, this.f35959c, this.f35960d, this.f35961e, this.f35962f);
    }
}
