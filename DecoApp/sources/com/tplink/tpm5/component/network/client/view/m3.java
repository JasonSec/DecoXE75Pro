package com.tplink.tpm5.component.network.client.view;

import android.content.DialogInterface;

public final /* synthetic */ class m3 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ClientDetailActivity f72791a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f72792b;

    public /* synthetic */ m3(ClientDetailActivity clientDetailActivity, boolean z10) {
        this.f72791a = clientDetailActivity;
        this.f72792b = z10;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f72791a.E4(this.f72792b, dialogInterface, i10);
    }
}
