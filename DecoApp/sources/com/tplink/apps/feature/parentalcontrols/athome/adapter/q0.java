package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.view.View;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.a;
import com.tplink.design.picker.TPTimePeriodPickerView;

public final /* synthetic */ class q0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s0 f35975a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTimePeriodPickerView f35976b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ a.C0329a f35977c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f35978d;

    public /* synthetic */ q0(s0 s0Var, TPTimePeriodPickerView tPTimePeriodPickerView, a.C0329a aVar, int i10) {
        this.f35975a = s0Var;
        this.f35976b = tPTimePeriodPickerView;
        this.f35977c = aVar;
        this.f35978d = i10;
    }

    public final void onClick(View view) {
        this.f35975a.Q(this.f35976b, this.f35977c, this.f35978d, view);
    }
}
