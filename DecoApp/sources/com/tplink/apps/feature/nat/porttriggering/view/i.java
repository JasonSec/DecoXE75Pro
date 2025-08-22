package com.tplink.apps.feature.nat.porttriggering.view;

import android.view.View;
import android.widget.AdapterView;

public final /* synthetic */ class i implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PortTriggeringActivity f32964a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f32965b;

    public /* synthetic */ i(PortTriggeringActivity portTriggeringActivity, View view) {
        this.f32964a = portTriggeringActivity;
        this.f32965b = view;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        PortTriggeringActivity.V2(this.f32964a, this.f32965b, adapterView, view, i10, j10);
    }
}
