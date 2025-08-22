package com.tplink.tpm5.component.network.qos.view;

import android.content.DialogInterface;

public final /* synthetic */ class g3 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ QosBandwidthSetActivity f74507a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f74508b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f74509c;

    public /* synthetic */ g3(QosBandwidthSetActivity qosBandwidthSetActivity, int i10, int i11) {
        this.f74507a = qosBandwidthSetActivity;
        this.f74508b = i10;
        this.f74509c = i11;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f74507a.W2(this.f74508b, this.f74509c, dialogInterface, i10);
    }
}
