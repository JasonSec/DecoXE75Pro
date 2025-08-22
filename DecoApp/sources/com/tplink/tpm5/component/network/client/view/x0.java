package com.tplink.tpm5.component.network.client.view;

import android.content.DialogInterface;

public final /* synthetic */ class x0 implements DialogInterface.OnCancelListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ClientAccessRequestFragment f72894a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f72895b;

    public /* synthetic */ x0(ClientAccessRequestFragment clientAccessRequestFragment, String str) {
        this.f72894a = clientAccessRequestFragment;
        this.f72895b = str;
    }

    public final void onCancel(DialogInterface dialogInterface) {
        this.f72894a.N3(this.f72895b, dialogInterface);
    }
}
