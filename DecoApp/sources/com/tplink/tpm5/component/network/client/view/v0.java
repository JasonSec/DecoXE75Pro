package com.tplink.tpm5.component.network.client.view;

import android.content.DialogInterface;

public final /* synthetic */ class v0 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ClientAccessRequestFragment f72874a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f72875b;

    public /* synthetic */ v0(ClientAccessRequestFragment clientAccessRequestFragment, String str) {
        this.f72874a = clientAccessRequestFragment;
        this.f72875b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f72874a.L3(this.f72875b, dialogInterface, i10);
    }
}
