package com.tplink.apps.feature.parentalcontrols.onthego.view;

import android.view.View;
import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.picker.TPWheelView;

public final /* synthetic */ class n implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OnTheGoProfileFragment f37923a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPWheelView f37924b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ProfileSummaryBean f37925c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ TPModalBottomSheet f37926d;

    public /* synthetic */ n(OnTheGoProfileFragment onTheGoProfileFragment, TPWheelView tPWheelView, ProfileSummaryBean profileSummaryBean, TPModalBottomSheet tPModalBottomSheet) {
        this.f37923a = onTheGoProfileFragment;
        this.f37924b = tPWheelView;
        this.f37925c = profileSummaryBean;
        this.f37926d = tPModalBottomSheet;
    }

    public final void onClick(View view) {
        this.f37923a.j2(this.f37924b, this.f37925c, this.f37926d, view);
    }
}
