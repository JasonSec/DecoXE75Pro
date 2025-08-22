package com.tplink.apps.feature.tss.adapter;

import android.view.View;
import com.tplink.apps.data.tss.model.TssDeviceBean;

public final /* synthetic */ class a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TssDeviceAdapter f43475a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TssDeviceBean f43476b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f43477c;

    public /* synthetic */ a(TssDeviceAdapter tssDeviceAdapter, TssDeviceBean tssDeviceBean, int i10) {
        this.f43475a = tssDeviceAdapter;
        this.f43476b = tssDeviceBean;
        this.f43477c = i10;
    }

    public final void onClick(View view) {
        TssDeviceAdapter.h(this.f43475a, this.f43476b, this.f43477c, view);
    }
}
