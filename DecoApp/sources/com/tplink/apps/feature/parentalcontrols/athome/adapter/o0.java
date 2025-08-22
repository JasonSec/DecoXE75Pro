package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.content.Context;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.a;
import com.tplink.apps.feature.parentalcontrols.athome.bean.c;
import com.tplink.design.picker.TPTimePeriodPickerView;

public final /* synthetic */ class o0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s0 f35941a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTimePeriodPickerView f35942b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f35943c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ c f35944d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ a.C0329a f35945e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Context f35946f;

    public /* synthetic */ o0(s0 s0Var, TPTimePeriodPickerView tPTimePeriodPickerView, int i10, c cVar, a.C0329a aVar, Context context) {
        this.f35941a = s0Var;
        this.f35942b = tPTimePeriodPickerView;
        this.f35943c = i10;
        this.f35944d = cVar;
        this.f35945e = aVar;
        this.f35946f = context;
    }

    public final void run() {
        this.f35941a.F(this.f35942b, this.f35943c, this.f35944d, this.f35945e, this.f35946f);
    }
}
