package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.content.Context;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.a;
import com.tplink.apps.feature.parentalcontrols.athome.bean.i;
import com.tplink.design.picker.TPTimePeriodPickerView;

public final /* synthetic */ class a3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e3 f35714a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTimePeriodPickerView f35715b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f35716c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ i f35717d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ a.C0329a f35718e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Context f35719f;

    public /* synthetic */ a3(e3 e3Var, TPTimePeriodPickerView tPTimePeriodPickerView, int i10, i iVar, a.C0329a aVar, Context context) {
        this.f35714a = e3Var;
        this.f35715b = tPTimePeriodPickerView;
        this.f35716c = i10;
        this.f35717d = iVar;
        this.f35718e = aVar;
        this.f35719f = context;
    }

    public final void run() {
        this.f35714a.H(this.f35715b, this.f35716c, this.f35717d, this.f35718e, this.f35719f);
    }
}
