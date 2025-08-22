package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.content.Context;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.a;
import com.tplink.apps.feature.parentalcontrols.athome.bean.c;
import com.tplink.design.picker.TPTimePeriodPickerView;

public final /* synthetic */ class n0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s0 f35929a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTimePeriodPickerView f35930b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f35931c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ c f35932d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ a.C0329a f35933e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Context f35934f;

    public /* synthetic */ n0(s0 s0Var, TPTimePeriodPickerView tPTimePeriodPickerView, int i10, c cVar, a.C0329a aVar, Context context) {
        this.f35929a = s0Var;
        this.f35930b = tPTimePeriodPickerView;
        this.f35931c = i10;
        this.f35932d = cVar;
        this.f35933e = aVar;
        this.f35934f = context;
    }

    public final void run() {
        this.f35929a.H(this.f35930b, this.f35931c, this.f35932d, this.f35933e, this.f35934f);
    }
}
