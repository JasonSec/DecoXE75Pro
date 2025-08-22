package com.tplink.tpm5.component.network.device.view;

import android.content.DialogInterface;

public final /* synthetic */ class b0 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DeviceDetailActivity f73539a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f73540b;

    public /* synthetic */ b0(DeviceDetailActivity deviceDetailActivity, boolean z10) {
        this.f73539a = deviceDetailActivity;
        this.f73540b = z10;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f73539a.q4(this.f73540b, dialogInterface, i10);
    }
}
