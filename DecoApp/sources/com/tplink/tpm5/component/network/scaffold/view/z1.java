package com.tplink.tpm5.component.network.scaffold.view;

import android.content.DialogInterface;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;

public final /* synthetic */ class z1 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ NetworkScaffoldFragment f75011a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f75012b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ClientBean f75013c;

    public /* synthetic */ z1(NetworkScaffoldFragment networkScaffoldFragment, int i10, ClientBean clientBean) {
        this.f75011a = networkScaffoldFragment;
        this.f75012b = i10;
        this.f75013c = clientBean;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f75011a.c4(this.f75012b, this.f75013c, dialogInterface, i10);
    }
}
