package com.tplink.tpm5.component.account.security.view;

import android.content.DialogInterface;

public final /* synthetic */ class g1 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ManageTrustDeviceFragment f58870a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f58871b;

    public /* synthetic */ g1(ManageTrustDeviceFragment manageTrustDeviceFragment, boolean z10) {
        this.f58870a = manageTrustDeviceFragment;
        this.f58871b = z10;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f58870a.C3(this.f58871b, dialogInterface, i10);
    }
}
