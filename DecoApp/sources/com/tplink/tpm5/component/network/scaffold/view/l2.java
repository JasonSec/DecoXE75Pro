package com.tplink.tpm5.component.network.scaffold.view;

import android.content.DialogInterface;

public final /* synthetic */ class l2 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ NetworkScaffoldFragment f74925a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f74926b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f74927c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f74928d;

    public /* synthetic */ l2(NetworkScaffoldFragment networkScaffoldFragment, String str, String str2, String str3) {
        this.f74925a = networkScaffoldFragment;
        this.f74926b = str;
        this.f74927c = str2;
        this.f74928d = str3;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f74925a.X4(this.f74926b, this.f74927c, this.f74928d, dialogInterface, i10);
    }
}
