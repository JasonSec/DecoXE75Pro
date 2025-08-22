package com.tplink.apps.feature.trafficusage.view;

import android.view.View;
import android.widget.AdapterView;

public final /* synthetic */ class b1 implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TrafficUsageInfoFragment f43301a;

    public /* synthetic */ b1(TrafficUsageInfoFragment trafficUsageInfoFragment) {
        this.f43301a = trafficUsageInfoFragment;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        TrafficUsageInfoFragment.e3(this.f43301a, adapterView, view, i10, j10);
    }
}
