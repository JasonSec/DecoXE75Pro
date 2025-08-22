package com.tplink.tpm5.component.network.client.view;

import android.content.DialogInterface;
import kj.a;

public final /* synthetic */ class b1 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ClientBlockListActivity f72680a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a f72681b;

    public /* synthetic */ b1(ClientBlockListActivity clientBlockListActivity, a aVar) {
        this.f72680a = clientBlockListActivity;
        this.f72681b = aVar;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f72680a.I2(this.f72681b, dialogInterface, i10);
    }
}
