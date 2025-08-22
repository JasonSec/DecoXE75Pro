package com.tplink.apps.feature.qos.dpi.view;

import android.content.DialogInterface;

public final /* synthetic */ class l implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DpiQosBandwidthSetSupportChangeUnitFragment f38625a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f38626b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f38627c;

    public /* synthetic */ l(DpiQosBandwidthSetSupportChangeUnitFragment dpiQosBandwidthSetSupportChangeUnitFragment, int i10, int i11) {
        this.f38625a = dpiQosBandwidthSetSupportChangeUnitFragment;
        this.f38626b = i10;
        this.f38627c = i11;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        DpiQosBandwidthSetSupportChangeUnitFragment.N1(this.f38625a, this.f38626b, this.f38627c, dialogInterface, i10);
    }
}
