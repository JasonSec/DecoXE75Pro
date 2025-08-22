package com.tplink.tpm5.component.network.qos.view;

import android.content.DialogInterface;

public final /* synthetic */ class z2 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ QosBandwidthFragment f74636a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f74637b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f74638c;

    public /* synthetic */ z2(QosBandwidthFragment qosBandwidthFragment, int i10, int i11) {
        this.f74636a = qosBandwidthFragment;
        this.f74637b = i10;
        this.f74638c = i11;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f74636a.x4(this.f74637b, this.f74638c, dialogInterface, i10);
    }
}
