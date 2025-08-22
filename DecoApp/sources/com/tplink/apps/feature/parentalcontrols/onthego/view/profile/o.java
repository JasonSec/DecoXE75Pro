package com.tplink.apps.feature.parentalcontrols.onthego.view.profile;

import android.view.View;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.picker.TPWheelView;

public final /* synthetic */ class o implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ KidProfileManageSheet f38021a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPWheelView f38022b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TPModalBottomSheet f38023c;

    public /* synthetic */ o(KidProfileManageSheet kidProfileManageSheet, TPWheelView tPWheelView, TPModalBottomSheet tPModalBottomSheet) {
        this.f38021a = kidProfileManageSheet;
        this.f38022b = tPWheelView;
        this.f38023c = tPModalBottomSheet;
    }

    public final void onClick(View view) {
        this.f38021a.f4(this.f38022b, this.f38023c, view);
    }
}
