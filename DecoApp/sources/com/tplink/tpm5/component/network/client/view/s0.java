package com.tplink.tpm5.component.network.client.view;

import android.content.DialogInterface;

public final /* synthetic */ class s0 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ClientAccessRequestFragment f72843a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f72844b;

    public /* synthetic */ s0(ClientAccessRequestFragment clientAccessRequestFragment, String str) {
        this.f72843a = clientAccessRequestFragment;
        this.f72844b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f72843a.R3(this.f72844b, dialogInterface, i10);
    }
}
