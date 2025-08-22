package com.tplink.tpm5.component.core.lifecycle;

import android.content.DialogInterface;

public final /* synthetic */ class z implements DialogInterface.OnDismissListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d0 f60679a;

    public /* synthetic */ z(d0 d0Var) {
        this.f60679a = d0Var;
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        this.f60679a.G(dialogInterface);
    }
}
