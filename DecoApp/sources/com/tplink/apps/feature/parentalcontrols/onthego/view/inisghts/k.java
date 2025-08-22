package com.tplink.apps.feature.parentalcontrols.onthego.view.inisghts;

import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.picker.TPWheelView;
import com.zyyoona7.wheel.WheelView;
import com.zyyoona7.wheel.adapter.a;
import java.util.List;
import vk.b;

public final /* synthetic */ class k implements b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OnTheGoInsightsActivity f37815a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f37816b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TPWheelView f37817c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ TPModalBottomSheet f37818d;

    public /* synthetic */ k(OnTheGoInsightsActivity onTheGoInsightsActivity, List list, TPWheelView tPWheelView, TPModalBottomSheet tPModalBottomSheet) {
        this.f37815a = onTheGoInsightsActivity;
        this.f37816b = list;
        this.f37817c = tPWheelView;
        this.f37818d = tPModalBottomSheet;
    }

    public final void b(WheelView wheelView, a aVar, int i10) {
        this.f37815a.j4(this.f37816b, this.f37817c, this.f37818d, wheelView, aVar, i10);
    }
}
