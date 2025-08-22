package com.tplink.apps.feature.tss.view;

import android.view.View;

public final /* synthetic */ class u implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f43516a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TssFoundLocalDeviceFragment f43517b;

    public /* synthetic */ u(boolean z10, TssFoundLocalDeviceFragment tssFoundLocalDeviceFragment) {
        this.f43516a = z10;
        this.f43517b = tssFoundLocalDeviceFragment;
    }

    public final void onClick(View view) {
        TssFoundLocalDeviceFragment.U3(this.f43516a, this.f43517b, view);
    }
}
