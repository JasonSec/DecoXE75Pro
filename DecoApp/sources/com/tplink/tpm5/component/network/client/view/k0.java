package com.tplink.tpm5.component.network.client.view;

import android.content.DialogInterface;

public final /* synthetic */ class k0 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ClientAccessModeActivity f72771a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f72772b;

    public /* synthetic */ k0(ClientAccessModeActivity clientAccessModeActivity, boolean z10) {
        this.f72771a = clientAccessModeActivity;
        this.f72772b = z10;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f72771a.G2(this.f72772b, dialogInterface, i10);
    }
}
