package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import com.tplink.apps.feature.parentalcontrols.athome.bean.i;
import com.tplink.design.picker.TPTimePeriodPickerView;

public final /* synthetic */ class r2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e3 f36012a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ i f36013b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TPTimePeriodPickerView f36014c;

    public /* synthetic */ r2(e3 e3Var, i iVar, TPTimePeriodPickerView tPTimePeriodPickerView) {
        this.f36012a = e3Var;
        this.f36013b = iVar;
        this.f36014c = tPTimePeriodPickerView;
    }

    public final void run() {
        this.f36012a.O(this.f36013b, this.f36014c);
    }
}
