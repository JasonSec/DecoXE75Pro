package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.content.Context;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.a;
import com.tplink.apps.feature.parentalcontrols.athome.bean.i;
import com.tplink.design.picker.TPTimePeriodPickerView;
import com.zyyoona7.wheel.WheelView;
import vk.b;

public final /* synthetic */ class s2 implements b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e3 f36023a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTimePeriodPickerView f36024b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ i f36025c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ a.C0329a f36026d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Context f36027e;

    public /* synthetic */ s2(e3 e3Var, TPTimePeriodPickerView tPTimePeriodPickerView, i iVar, a.C0329a aVar, Context context) {
        this.f36023a = e3Var;
        this.f36024b = tPTimePeriodPickerView;
        this.f36025c = iVar;
        this.f36026d = aVar;
        this.f36027e = context;
    }

    public final void b(WheelView wheelView, com.zyyoona7.wheel.adapter.a aVar, int i10) {
        this.f36023a.K(this.f36024b, this.f36025c, this.f36026d, this.f36027e, wheelView, aVar, i10);
    }
}
