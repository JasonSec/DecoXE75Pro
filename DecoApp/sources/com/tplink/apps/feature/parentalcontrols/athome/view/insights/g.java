package com.tplink.apps.feature.parentalcontrols.athome.view.insights;

import com.tplink.design.picker.TPWheelView;
import com.zyyoona7.wheel.WheelView;
import com.zyyoona7.wheel.adapter.a;
import java.util.List;
import vk.b;

public final /* synthetic */ class g implements b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AtHomeInsightsActivity f36824a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f36825b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f36826c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ TPWheelView f36827d;

    public /* synthetic */ g(AtHomeInsightsActivity atHomeInsightsActivity, List list, boolean z10, TPWheelView tPWheelView) {
        this.f36824a = atHomeInsightsActivity;
        this.f36825b = list;
        this.f36826c = z10;
        this.f36827d = tPWheelView;
    }

    public final void b(WheelView wheelView, a aVar, int i10) {
        this.f36824a.t3(this.f36825b, this.f36826c, this.f36827d, wheelView, aVar, i10);
    }
}
