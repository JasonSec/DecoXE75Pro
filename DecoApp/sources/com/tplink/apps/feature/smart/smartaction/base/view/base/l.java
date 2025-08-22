package com.tplink.apps.feature.smart.smartaction.base.view.base;

import com.tplink.design.picker.TPTimePeriodPickerView;
import com.zyyoona7.wheel.WheelView;
import com.zyyoona7.wheel.adapter.a;
import vk.b;

public final /* synthetic */ class l implements b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SmartActionBaseSettingFragment f42552a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTimePeriodPickerView f42553b;

    public /* synthetic */ l(SmartActionBaseSettingFragment smartActionBaseSettingFragment, TPTimePeriodPickerView tPTimePeriodPickerView) {
        this.f42552a = smartActionBaseSettingFragment;
        this.f42553b = tPTimePeriodPickerView;
    }

    public final void b(WheelView wheelView, a aVar, int i10) {
        this.f42552a.t4(this.f42553b, wheelView, aVar, i10);
    }
}
