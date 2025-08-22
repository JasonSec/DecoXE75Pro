package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import com.tplink.apps.feature.parentalcontrols.athome.bean.i;
import com.tplink.design.picker.TPTimePeriodPickerView;

public final /* synthetic */ class w2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e3 f36077a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ i f36078b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TPTimePeriodPickerView f36079c;

    public /* synthetic */ w2(e3 e3Var, i iVar, TPTimePeriodPickerView tPTimePeriodPickerView) {
        this.f36077a = e3Var;
        this.f36078b = iVar;
        this.f36079c = tPTimePeriodPickerView;
    }

    public final void run() {
        this.f36077a.E(this.f36078b, this.f36079c);
    }
}
