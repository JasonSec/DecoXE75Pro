package com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.applimit;

import android.view.View;
import android.widget.AdapterView;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule;

public final /* synthetic */ class h implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DpiAppLimitsFragment f36433a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ProfileDpiAppLimitRule f36434b;

    public /* synthetic */ h(DpiAppLimitsFragment dpiAppLimitsFragment, ProfileDpiAppLimitRule profileDpiAppLimitRule) {
        this.f36433a = dpiAppLimitsFragment;
        this.f36434b = profileDpiAppLimitRule;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        this.f36433a.k2(this.f36434b, adapterView, view, i10, j10);
    }
}
