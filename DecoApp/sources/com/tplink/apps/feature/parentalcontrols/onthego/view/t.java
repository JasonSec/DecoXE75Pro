package com.tplink.apps.feature.parentalcontrols.onthego.view;

import android.view.View;
import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.picker.TPWheelView;
import java.util.List;

public final /* synthetic */ class t implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OnTheGoProfileFragment f38088a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ProfileSummaryBean f38089b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TPWheelView f38090c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ List f38091d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ TPModalBottomSheet f38092e;

    public /* synthetic */ t(OnTheGoProfileFragment onTheGoProfileFragment, ProfileSummaryBean profileSummaryBean, TPWheelView tPWheelView, List list, TPModalBottomSheet tPModalBottomSheet) {
        this.f38088a = onTheGoProfileFragment;
        this.f38089b = profileSummaryBean;
        this.f38090c = tPWheelView;
        this.f38091d = list;
        this.f38092e = tPModalBottomSheet;
    }

    public final void onClick(View view) {
        this.f38088a.m2(this.f38089b, this.f38090c, this.f38091d, this.f38092e, view);
    }
}
