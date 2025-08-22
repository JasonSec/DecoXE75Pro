package com.tplink.tpm5.component.network.device.view;

import android.content.DialogInterface;

public final /* synthetic */ class m implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DeviceDetailActivity f73630a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f73631b;

    public /* synthetic */ m(DeviceDetailActivity deviceDetailActivity, boolean z10) {
        this.f73630a = deviceDetailActivity;
        this.f73631b = z10;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f73630a.k4(this.f73631b, dialogInterface, i10);
    }
}
