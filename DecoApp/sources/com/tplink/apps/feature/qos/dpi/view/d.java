package com.tplink.apps.feature.qos.dpi.view;

import android.content.DialogInterface;

public final /* synthetic */ class d implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DpiQosBandwidthSetFragment f38592a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ double f38593b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ double f38594c;

    public /* synthetic */ d(DpiQosBandwidthSetFragment dpiQosBandwidthSetFragment, double d10, double d11) {
        this.f38592a = dpiQosBandwidthSetFragment;
        this.f38593b = d10;
        this.f38594c = d11;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        DpiQosBandwidthSetFragment.c2(this.f38592a, this.f38593b, this.f38594c, dialogInterface, i10);
    }
}
