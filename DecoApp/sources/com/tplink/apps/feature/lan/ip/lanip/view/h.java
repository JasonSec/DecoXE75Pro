package com.tplink.apps.feature.lan.ip.lanip.view;

import android.view.View;
import android.widget.AdapterView;

public final /* synthetic */ class h implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LanFlowControlFragment f32207a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f32208b;

    public /* synthetic */ h(LanFlowControlFragment lanFlowControlFragment, boolean z10) {
        this.f32207a = lanFlowControlFragment;
        this.f32208b = z10;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        LanFlowControlFragment.L1(this.f32207a, this.f32208b, adapterView, view, i10, j10);
    }
}
