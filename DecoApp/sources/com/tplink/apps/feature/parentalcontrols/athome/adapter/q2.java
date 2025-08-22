package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.view.View;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.a;
import com.tplink.design.picker.TPTimePeriodPickerView;

public final /* synthetic */ class q2 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e3 f35980a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTimePeriodPickerView f35981b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ a.C0329a f35982c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f35983d;

    public /* synthetic */ q2(e3 e3Var, TPTimePeriodPickerView tPTimePeriodPickerView, a.C0329a aVar, int i10) {
        this.f35980a = e3Var;
        this.f35981b = tPTimePeriodPickerView;
        this.f35982c = aVar;
        this.f35983d = i10;
    }

    public final void onClick(View view) {
        this.f35980a.Q(this.f35981b, this.f35982c, this.f35983d, view);
    }
}
