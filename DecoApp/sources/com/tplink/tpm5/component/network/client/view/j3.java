package com.tplink.tpm5.component.network.client.view;

import android.content.DialogInterface;

public final /* synthetic */ class j3 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ClientDetailActivity f72761a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f72762b;

    public /* synthetic */ j3(ClientDetailActivity clientDetailActivity, boolean z10) {
        this.f72761a = clientDetailActivity;
        this.f72762b = z10;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f72761a.K4(this.f72762b, dialogInterface, i10);
    }
}
