package com.tplink.tpm5.component.network.client.view;

import android.content.DialogInterface;

public final /* synthetic */ class w0 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ClientAccessRequestFragment f72883a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f72884b;

    public /* synthetic */ w0(ClientAccessRequestFragment clientAccessRequestFragment, String str) {
        this.f72883a = clientAccessRequestFragment;
        this.f72884b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f72883a.M3(this.f72884b, dialogInterface, i10);
    }
}
