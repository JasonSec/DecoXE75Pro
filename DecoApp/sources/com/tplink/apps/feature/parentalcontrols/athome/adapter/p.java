package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.view.View;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightDpiUsedClient;

public final /* synthetic */ class p implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r f35955a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ProfileInsightDpiUsedClient f35956b;

    public /* synthetic */ p(r rVar, ProfileInsightDpiUsedClient profileInsightDpiUsedClient) {
        this.f35955a = rVar;
        this.f35956b = profileInsightDpiUsedClient;
    }

    public final void onClick(View view) {
        this.f35955a.h(this.f35956b, view);
    }
}
