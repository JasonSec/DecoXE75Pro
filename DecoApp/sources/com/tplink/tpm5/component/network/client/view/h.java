package com.tplink.tpm5.component.network.client.view;

import android.content.DialogInterface;

public final /* synthetic */ class h implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ClientAccessControlActivity f72733a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f72734b;

    public /* synthetic */ h(ClientAccessControlActivity clientAccessControlActivity, String str) {
        this.f72733a = clientAccessControlActivity;
        this.f72734b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f72733a.l3(this.f72734b, dialogInterface, i10);
    }
}
