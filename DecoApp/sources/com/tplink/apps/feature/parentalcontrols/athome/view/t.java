package com.tplink.apps.feature.parentalcontrols.athome.view;

import com.tplink.design.picker.TPWheelView;
import com.zyyoona7.wheel.WheelView;
import com.zyyoona7.wheel.adapter.a;
import java.util.List;
import vk.b;

public final /* synthetic */ class t implements b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AtHomeProfileFragment f37083a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f37084b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f37085c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ TPWheelView f37086d;

    public /* synthetic */ t(AtHomeProfileFragment atHomeProfileFragment, List list, boolean z10, TPWheelView tPWheelView) {
        this.f37083a = atHomeProfileFragment;
        this.f37084b = list;
        this.f37085c = z10;
        this.f37086d = tPWheelView;
    }

    public final void b(WheelView wheelView, a aVar, int i10) {
        this.f37083a.O2(this.f37084b, this.f37085c, this.f37086d, wheelView, aVar, i10);
    }
}
