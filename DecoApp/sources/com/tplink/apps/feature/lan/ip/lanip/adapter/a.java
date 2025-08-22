package com.tplink.apps.feature.lan.ip.lanip.adapter;

import android.view.View;

public final /* synthetic */ class a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ConnectionTypeSelectAdapter f32023a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f32024b;

    public /* synthetic */ a(ConnectionTypeSelectAdapter connectionTypeSelectAdapter, String str) {
        this.f32023a = connectionTypeSelectAdapter;
        this.f32024b = str;
    }

    public final void onClick(View view) {
        ConnectionTypeSelectAdapter.k(this.f32023a, this.f32024b, view);
    }
}
