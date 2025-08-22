package com.tplink.tpm5.component.more.vpn.view.client.detail;

import android.content.DialogInterface;
import com.tplink.tpm5.component.more.vpn.bean.a;

public final /* synthetic */ class c implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ClientManageActivity f69644a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a f69645b;

    public /* synthetic */ c(ClientManageActivity clientManageActivity, a aVar) {
        this.f69644a = clientManageActivity;
        this.f69645b = aVar;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        ClientManageActivity.s2(this.f69644a, this.f69645b, dialogInterface, i10);
    }
}
