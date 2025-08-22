package com.tplink.tpm5.component.more.wireless.view;

import android.content.DialogInterface;

public final /* synthetic */ class n6 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WirelessChannelLimitsSettingActivity f71478a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f71479b;

    public /* synthetic */ n6(WirelessChannelLimitsSettingActivity wirelessChannelLimitsSettingActivity, boolean z10) {
        this.f71478a = wirelessChannelLimitsSettingActivity;
        this.f71479b = z10;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f71478a.H2(this.f71479b, dialogInterface, i10);
    }
}
