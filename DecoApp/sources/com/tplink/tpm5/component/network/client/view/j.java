package com.tplink.tpm5.component.network.client.view;

import android.content.DialogInterface;

public final /* synthetic */ class j implements DialogInterface.OnCancelListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ClientAccessControlActivity f72757a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f72758b;

    public /* synthetic */ j(ClientAccessControlActivity clientAccessControlActivity, String str) {
        this.f72757a = clientAccessControlActivity;
        this.f72758b = str;
    }

    public final void onCancel(DialogInterface dialogInterface) {
        this.f72757a.k3(this.f72758b, dialogInterface);
    }
}
