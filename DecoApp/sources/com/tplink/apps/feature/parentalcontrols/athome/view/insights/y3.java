package com.tplink.apps.feature.parentalcontrols.athome.view.insights;

import android.view.View;
import com.tplink.design.picker.TPWheelView;

public final /* synthetic */ class y3 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPWheelView f36951a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FlexibleBlockProfileFragment f36952b;

    public /* synthetic */ y3(TPWheelView tPWheelView, FlexibleBlockProfileFragment flexibleBlockProfileFragment) {
        this.f36951a = tPWheelView;
        this.f36952b = flexibleBlockProfileFragment;
    }

    public final void onClick(View view) {
        FlexibleBlockProfileFragment.z3(this.f36951a, this.f36952b, view);
    }
}
