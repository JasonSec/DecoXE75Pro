package com.tplink.apps.feature.parentalcontrols.onthego.adapter;

import android.view.View;
import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;

public final /* synthetic */ class m implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s f37587a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ProfileSummaryBean f37588b;

    public /* synthetic */ m(s sVar, ProfileSummaryBean profileSummaryBean) {
        this.f37587a = sVar;
        this.f37588b = profileSummaryBean;
    }

    public final void onClick(View view) {
        this.f37587a.R(this.f37588b, view);
    }
}
