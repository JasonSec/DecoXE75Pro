package com.tplink.apps.feature.smart.smartaction.base.view.base;

import com.tplink.design.picker.TPTimePeriodPickerView;
import com.zyyoona7.wheel.WheelView;
import com.zyyoona7.wheel.adapter.a;
import vk.b;

public final /* synthetic */ class q implements b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SmartActionBaseSettingFragment f42559a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTimePeriodPickerView f42560b;

    public /* synthetic */ q(SmartActionBaseSettingFragment smartActionBaseSettingFragment, TPTimePeriodPickerView tPTimePeriodPickerView) {
        this.f42559a = smartActionBaseSettingFragment;
        this.f42560b = tPTimePeriodPickerView;
    }

    public final void b(WheelView wheelView, a aVar, int i10) {
        this.f42559a.o4(this.f42560b, wheelView, aVar, i10);
    }
}
