package com.tplink.apps.feature.parentalcontrols.onthego.view;

import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.picker.TPWheelView;
import com.zyyoona7.wheel.WheelView;
import com.zyyoona7.wheel.adapter.a;
import java.util.List;
import vk.b;

public final /* synthetic */ class s implements b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OnTheGoProfileFragment f38068a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ProfileSummaryBean f38069b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ List f38070c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ TPWheelView f38071d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ TPModalBottomSheet f38072e;

    public /* synthetic */ s(OnTheGoProfileFragment onTheGoProfileFragment, ProfileSummaryBean profileSummaryBean, List list, TPWheelView tPWheelView, TPModalBottomSheet tPModalBottomSheet) {
        this.f38068a = onTheGoProfileFragment;
        this.f38069b = profileSummaryBean;
        this.f38070c = list;
        this.f38071d = tPWheelView;
        this.f38072e = tPModalBottomSheet;
    }

    public final void b(WheelView wheelView, a aVar, int i10) {
        this.f38068a.k2(this.f38069b, this.f38070c, this.f38071d, this.f38072e, wheelView, aVar, i10);
    }
}
