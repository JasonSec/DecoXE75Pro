package com.tplink.tpm5.component.network.client.view;

import android.content.DialogInterface;
import kj.a;

public final /* synthetic */ class b0 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ClientAccessControlActivity f72678a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a f72679b;

    public /* synthetic */ b0(ClientAccessControlActivity clientAccessControlActivity, a aVar) {
        this.f72678a = clientAccessControlActivity;
        this.f72679b = aVar;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f72678a.v3(this.f72679b, dialogInterface, i10);
    }
}
