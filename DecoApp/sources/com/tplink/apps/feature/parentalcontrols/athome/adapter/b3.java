package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.content.Context;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.a;
import com.tplink.apps.feature.parentalcontrols.athome.bean.i;
import com.tplink.design.picker.TPTimePeriodPickerView;

public final /* synthetic */ class b3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e3 f35737a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTimePeriodPickerView f35738b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ i f35739c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f35740d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ a.C0329a f35741e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Context f35742f;

    public /* synthetic */ b3(e3 e3Var, TPTimePeriodPickerView tPTimePeriodPickerView, i iVar, int i10, a.C0329a aVar, Context context) {
        this.f35737a = e3Var;
        this.f35738b = tPTimePeriodPickerView;
        this.f35739c = iVar;
        this.f35740d = i10;
        this.f35741e = aVar;
        this.f35742f = context;
    }

    public final void run() {
        this.f35737a.L(this.f35738b, this.f35739c, this.f35740d, this.f35741e, this.f35742f);
    }
}
