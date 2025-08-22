package com.tplink.tpm5.component.network.device.view;

import android.content.DialogInterface;

public final /* synthetic */ class c0 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DeviceDetailActivity f73548a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f73549b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f73550c;

    public /* synthetic */ c0(DeviceDetailActivity deviceDetailActivity, boolean z10, boolean z11) {
        this.f73548a = deviceDetailActivity;
        this.f73549b = z10;
        this.f73550c = z11;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f73548a.r4(this.f73549b, this.f73550c, dialogInterface, i10);
    }
}
