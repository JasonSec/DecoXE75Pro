package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.content.Context;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.a;
import com.tplink.apps.feature.parentalcontrols.athome.bean.i;
import com.tplink.design.picker.TPTimePeriodPickerView;

public final /* synthetic */ class d3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e3 f35776a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTimePeriodPickerView f35777b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f35778c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ i f35779d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ a.C0329a f35780e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Context f35781f;

    public /* synthetic */ d3(e3 e3Var, TPTimePeriodPickerView tPTimePeriodPickerView, int i10, i iVar, a.C0329a aVar, Context context) {
        this.f35776a = e3Var;
        this.f35777b = tPTimePeriodPickerView;
        this.f35778c = i10;
        this.f35779d = iVar;
        this.f35780e = aVar;
        this.f35781f = context;
    }

    public final void run() {
        this.f35776a.F(this.f35777b, this.f35778c, this.f35779d, this.f35780e, this.f35781f);
    }
}
