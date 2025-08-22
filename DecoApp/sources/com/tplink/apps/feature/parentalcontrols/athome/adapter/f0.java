package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import com.tplink.apps.feature.parentalcontrols.athome.bean.c;
import com.tplink.design.picker.TPTimePeriodPickerView;

public final /* synthetic */ class f0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s0 f35798a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ c f35799b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TPTimePeriodPickerView f35800c;

    public /* synthetic */ f0(s0 s0Var, c cVar, TPTimePeriodPickerView tPTimePeriodPickerView) {
        this.f35798a = s0Var;
        this.f35799b = cVar;
        this.f35800c = tPTimePeriodPickerView;
    }

    public final void run() {
        this.f35798a.O(this.f35799b, this.f35800c);
    }
}
