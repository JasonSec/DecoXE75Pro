package com.tplink.tpm5.component.network.device.view;

import android.view.View;

public final /* synthetic */ class j6 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DiagnoseFragment f73611a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f73612b;

    public /* synthetic */ j6(DiagnoseFragment diagnoseFragment, boolean z10) {
        this.f73611a = diagnoseFragment;
        this.f73612b = z10;
    }

    public final void onClick(View view) {
        this.f73611a.q1(this.f73612b, view);
    }
}
