package com.tplink.apps.feature.trafficusage.adapter;

import android.view.View;
import com.tplink.apps.data.trafficusage.model.TrafficUsageClientBean;

public final /* synthetic */ class a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TrafficUsageAdapter f43212a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TrafficUsageClientBean f43213b;

    public /* synthetic */ a(TrafficUsageAdapter trafficUsageAdapter, TrafficUsageClientBean trafficUsageClientBean) {
        this.f43212a = trafficUsageAdapter;
        this.f43213b = trafficUsageClientBean;
    }

    public final void onClick(View view) {
        TrafficUsageAdapter.l(this.f43212a, this.f43213b, view);
    }
}
