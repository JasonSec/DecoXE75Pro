package com.tplink.apps.feature.smart.smartaction.trigger.view;

import android.view.View;
import com.google.android.material.timepicker.MaterialTimePicker;

public final /* synthetic */ class e2 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SmartTriggerTimeSettingFragment f42867a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f42868b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ MaterialTimePicker f42869c;

    public /* synthetic */ e2(SmartTriggerTimeSettingFragment smartTriggerTimeSettingFragment, boolean z10, MaterialTimePicker materialTimePicker) {
        this.f42867a = smartTriggerTimeSettingFragment;
        this.f42868b = z10;
        this.f42869c = materialTimePicker;
    }

    public final void onClick(View view) {
        this.f42867a.c4(this.f42868b, this.f42869c, view);
    }
}
