package com.tplink.apps.feature.parentalcontrols.onthego.view;

import android.view.View;
import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import com.tplink.design.bottomsheet.TPModalBottomSheet;

public final /* synthetic */ class r implements TPModalBottomSheet.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OnTheGoProfileFragment f38066a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ProfileSummaryBean f38067b;

    public /* synthetic */ r(OnTheGoProfileFragment onTheGoProfileFragment, ProfileSummaryBean profileSummaryBean) {
        this.f38066a = onTheGoProfileFragment;
        this.f38067b = profileSummaryBean;
    }

    public final void a(TPModalBottomSheet tPModalBottomSheet, View view) {
        this.f38066a.w2(this.f38067b, tPModalBottomSheet, view);
    }
}
