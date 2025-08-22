package com.tplink.apps.feature.parentalcontrols.onthego.view;

import android.view.View;
import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import com.tplink.design.bottomsheet.TPModalBottomSheet;

public final /* synthetic */ class k implements TPModalBottomSheet.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OnTheGoProfileFragment f37844a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ProfileSummaryBean f37845b;

    public /* synthetic */ k(OnTheGoProfileFragment onTheGoProfileFragment, ProfileSummaryBean profileSummaryBean) {
        this.f37844a = onTheGoProfileFragment;
        this.f37845b = profileSummaryBean;
    }

    public final void a(TPModalBottomSheet tPModalBottomSheet, View view) {
        this.f37844a.x2(this.f37845b, tPModalBottomSheet, view);
    }
}
