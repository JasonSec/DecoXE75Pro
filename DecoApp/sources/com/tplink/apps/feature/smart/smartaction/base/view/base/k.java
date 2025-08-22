package com.tplink.apps.feature.smart.smartaction.base.view.base;

import com.tplink.design.picker.TPTimePeriodPickerView;
import com.zyyoona7.wheel.WheelView;
import com.zyyoona7.wheel.adapter.a;
import vk.b;

public final /* synthetic */ class k implements b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SmartActionBaseSettingFragment f42550a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTimePeriodPickerView f42551b;

    public /* synthetic */ k(SmartActionBaseSettingFragment smartActionBaseSettingFragment, TPTimePeriodPickerView tPTimePeriodPickerView) {
        this.f42550a = smartActionBaseSettingFragment;
        this.f42551b = tPTimePeriodPickerView;
    }

    public final void b(WheelView wheelView, a aVar, int i10) {
        this.f42550a.r4(this.f42551b, wheelView, aVar, i10);
    }
}
