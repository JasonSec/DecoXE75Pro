package com.tplink.apps.feature.advanced.more.rebootschedule.view;

import android.view.View;
import com.google.android.material.timepicker.MaterialTimePicker;
import gm.l;

public final /* synthetic */ class i implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MaterialTimePicker f30237a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ l f30238b;

    public /* synthetic */ i(MaterialTimePicker materialTimePicker, l lVar) {
        this.f30237a = materialTimePicker;
        this.f30238b = lVar;
    }

    public final void onClick(View view) {
        RebootScheduleFragment.V1(this.f30237a, this.f30238b, view);
    }
}
