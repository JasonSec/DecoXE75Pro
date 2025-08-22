package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import com.tplink.apps.feature.parentalcontrols.athome.bean.c;
import com.tplink.design.picker.TPTimePeriodPickerView;

public final /* synthetic */ class e0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s0 f35786a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ c f35787b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TPTimePeriodPickerView f35788c;

    public /* synthetic */ e0(s0 s0Var, c cVar, TPTimePeriodPickerView tPTimePeriodPickerView) {
        this.f35786a = s0Var;
        this.f35787b = cVar;
        this.f35788c = tPTimePeriodPickerView;
    }

    public final void run() {
        this.f35786a.E(this.f35787b, this.f35788c);
    }
}
