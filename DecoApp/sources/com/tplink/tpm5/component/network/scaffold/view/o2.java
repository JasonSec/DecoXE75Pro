package com.tplink.tpm5.component.network.scaffold.view;

import android.content.DialogInterface;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;

public final /* synthetic */ class o2 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ NetworkScaffoldFragment f74955a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ClientBean f74956b;

    public /* synthetic */ o2(NetworkScaffoldFragment networkScaffoldFragment, ClientBean clientBean) {
        this.f74955a = networkScaffoldFragment;
        this.f74956b = clientBean;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f74955a.v4(this.f74956b, dialogInterface, i10);
    }
}
