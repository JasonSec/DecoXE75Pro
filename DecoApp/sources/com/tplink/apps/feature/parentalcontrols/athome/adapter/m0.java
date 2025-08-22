package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.content.Context;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.a;
import com.tplink.apps.feature.parentalcontrols.athome.bean.c;
import com.tplink.design.picker.TPTimePeriodPickerView;

public final /* synthetic */ class m0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s0 f35919a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTimePeriodPickerView f35920b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ c f35921c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f35922d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ a.C0329a f35923e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Context f35924f;

    public /* synthetic */ m0(s0 s0Var, TPTimePeriodPickerView tPTimePeriodPickerView, c cVar, int i10, a.C0329a aVar, Context context) {
        this.f35919a = s0Var;
        this.f35920b = tPTimePeriodPickerView;
        this.f35921c = cVar;
        this.f35922d = i10;
        this.f35923e = aVar;
        this.f35924f = context;
    }

    public final void run() {
        this.f35919a.L(this.f35920b, this.f35921c, this.f35922d, this.f35923e, this.f35924f);
    }
}
