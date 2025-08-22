package com.tplink.lib.networktoolsbox.ui.monitor.view;

import com.google.android.material.appbar.AppBarLayout;

public final /* synthetic */ class k implements AppBarLayout.OnOffsetChangedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MonitorHomeFragment f54453a;

    public /* synthetic */ k(MonitorHomeFragment monitorHomeFragment) {
        this.f54453a = monitorHomeFragment;
    }

    public final void onOffsetChanged(AppBarLayout appBarLayout, int i10) {
        MonitorHomeFragment.p1(this.f54453a, appBarLayout, i10);
    }
}
