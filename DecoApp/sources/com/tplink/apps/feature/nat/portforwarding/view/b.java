package com.tplink.apps.feature.nat.portforwarding.view;

import android.view.View;
import android.widget.AdapterView;

public final /* synthetic */ class b implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PortForwardingActivity f32795a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f32796b;

    public /* synthetic */ b(PortForwardingActivity portForwardingActivity, View view) {
        this.f32795a = portForwardingActivity;
        this.f32796b = view;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        PortForwardingActivity.T2(this.f32795a, this.f32796b, adapterView, view, i10, j10);
    }
}
