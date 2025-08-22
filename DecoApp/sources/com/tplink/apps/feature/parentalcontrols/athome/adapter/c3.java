package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.content.Context;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.a;
import com.tplink.apps.feature.parentalcontrols.athome.bean.i;
import com.tplink.design.picker.TPTimePeriodPickerView;

public final /* synthetic */ class c3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e3 f35759a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTimePeriodPickerView f35760b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f35761c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ i f35762d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ a.C0329a f35763e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Context f35764f;

    public /* synthetic */ c3(e3 e3Var, TPTimePeriodPickerView tPTimePeriodPickerView, int i10, i iVar, a.C0329a aVar, Context context) {
        this.f35759a = e3Var;
        this.f35760b = tPTimePeriodPickerView;
        this.f35761c = i10;
        this.f35762d = iVar;
        this.f35763e = aVar;
        this.f35764f = context;
    }

    public final void run() {
        this.f35759a.P(this.f35760b, this.f35761c, this.f35762d, this.f35763e, this.f35764f);
    }
}
