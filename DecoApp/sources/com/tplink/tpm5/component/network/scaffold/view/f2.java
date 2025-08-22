package com.tplink.tpm5.component.network.scaffold.view;

import android.content.DialogInterface;

public final /* synthetic */ class f2 implements DialogInterface.OnDismissListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ NetworkScaffoldFragment f74894a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f74895b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f74896c;

    public /* synthetic */ f2(NetworkScaffoldFragment networkScaffoldFragment, String str, boolean z10) {
        this.f74894a = networkScaffoldFragment;
        this.f74895b = str;
        this.f74896c = z10;
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        this.f74894a.Z4(this.f74895b, this.f74896c, dialogInterface);
    }
}
