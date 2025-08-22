package com.tplink.apps.feature.smart.smartaction.schedule.view;

import android.view.View;
import com.google.android.material.timepicker.MaterialTimePicker;

public final /* synthetic */ class h0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SmartScheduleEditActivity f42637a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MaterialTimePicker f42638b;

    public /* synthetic */ h0(SmartScheduleEditActivity smartScheduleEditActivity, MaterialTimePicker materialTimePicker) {
        this.f42637a = smartScheduleEditActivity;
        this.f42638b = materialTimePicker;
    }

    public final void onClick(View view) {
        this.f42637a.k3(this.f42638b, view);
    }
}
