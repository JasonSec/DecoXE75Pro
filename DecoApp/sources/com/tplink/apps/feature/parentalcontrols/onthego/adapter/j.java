package com.tplink.apps.feature.parentalcontrols.onthego.adapter;

import android.view.View;
import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;

public final /* synthetic */ class j implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s f37583a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ProfileSummaryBean f37584b;

    public /* synthetic */ j(s sVar, ProfileSummaryBean profileSummaryBean) {
        this.f37583a = sVar;
        this.f37584b = profileSummaryBean;
    }

    public final void onClick(View view) {
        this.f37583a.P(this.f37584b, view);
    }
}
