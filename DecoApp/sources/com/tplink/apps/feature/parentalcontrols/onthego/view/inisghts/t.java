package com.tplink.apps.feature.parentalcontrols.onthego.view.inisghts;

import android.view.View;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.picker.TPWheelView;

public final /* synthetic */ class t implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OnTheGoInsightsActivity f37834a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPWheelView f37835b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TPModalBottomSheet f37836c;

    public /* synthetic */ t(OnTheGoInsightsActivity onTheGoInsightsActivity, TPWheelView tPWheelView, TPModalBottomSheet tPModalBottomSheet) {
        this.f37834a = onTheGoInsightsActivity;
        this.f37835b = tPWheelView;
        this.f37836c = tPModalBottomSheet;
    }

    public final void onClick(View view) {
        this.f37834a.i4(this.f37835b, this.f37836c, view);
    }
}
