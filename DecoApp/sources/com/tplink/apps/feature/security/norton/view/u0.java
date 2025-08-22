package com.tplink.apps.feature.security.norton.view;

import android.view.View;
import android.widget.AdapterView;

public final /* synthetic */ class u0 implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PortCheckerHistoryListFragment f39889a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f39890b;

    public /* synthetic */ u0(PortCheckerHistoryListFragment portCheckerHistoryListFragment, String str) {
        this.f39889a = portCheckerHistoryListFragment;
        this.f39890b = str;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        PortCheckerHistoryListFragment.K1(this.f39889a, this.f39890b, adapterView, view, i10, j10);
    }
}
