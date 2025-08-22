package com.tplink.tpm5.component.network.client.view;

import android.content.DialogInterface;

public final /* synthetic */ class i implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ClientAccessControlActivity f72747a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f72748b;

    public /* synthetic */ i(ClientAccessControlActivity clientAccessControlActivity, String str) {
        this.f72747a = clientAccessControlActivity;
        this.f72748b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f72747a.j3(this.f72748b, dialogInterface, i10);
    }
}
