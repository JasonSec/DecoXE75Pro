package com.tplink.apps.feature.smart.smartaction.schedule.view;

import android.view.View;
import com.google.android.material.timepicker.MaterialTimePicker;

public final /* synthetic */ class m implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SmartScheduleAddFragment f42647a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MaterialTimePicker f42648b;

    public /* synthetic */ m(SmartScheduleAddFragment smartScheduleAddFragment, MaterialTimePicker materialTimePicker) {
        this.f42647a = smartScheduleAddFragment;
        this.f42648b = materialTimePicker;
    }

    public final void onClick(View view) {
        this.f42647a.x4(this.f42648b, view);
    }
}
