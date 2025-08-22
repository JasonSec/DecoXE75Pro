package com.tplink.tpm5.component.network.device.view;

import android.content.DialogInterface;

public final /* synthetic */ class p2 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DeviceListActivity f73660a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f73661b;

    public /* synthetic */ p2(DeviceListActivity deviceListActivity, boolean z10) {
        this.f73660a = deviceListActivity;
        this.f73661b = z10;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f73660a.c4(this.f73661b, dialogInterface, i10);
    }
}
