package com.tplink.apps.feature.parentalcontrols.onthego.view;

import android.view.View;
import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;

public final /* synthetic */ class c0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OnTheGoProfileFragment f37737a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ProfileSummaryBean f37738b;

    public /* synthetic */ c0(OnTheGoProfileFragment onTheGoProfileFragment, ProfileSummaryBean profileSummaryBean) {
        this.f37737a = onTheGoProfileFragment;
        this.f37738b = profileSummaryBean;
    }

    public final void onClick(View view) {
        this.f37737a.s2(this.f37738b, view);
    }
}
