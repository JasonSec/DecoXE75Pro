package com.tplink.tpm5.component.more.vpn.view.client.detail;

import android.content.DialogInterface;

public final /* synthetic */ class o implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ServerManageActivity f69657a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f69658b;

    public /* synthetic */ o(ServerManageActivity serverManageActivity, String str) {
        this.f69657a = serverManageActivity;
        this.f69658b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        ServerManageActivity.N2(this.f69657a, this.f69658b, dialogInterface, i10);
    }
}
