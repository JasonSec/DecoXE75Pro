package com.tplink.tpm5.component.network.client.view;

import android.content.DialogInterface;
import kj.a;

public final /* synthetic */ class d implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ClientAccessControlActivity f72697a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a f72698b;

    public /* synthetic */ d(ClientAccessControlActivity clientAccessControlActivity, a aVar) {
        this.f72697a = clientAccessControlActivity;
        this.f72698b = aVar;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f72697a.t3(this.f72698b, dialogInterface, i10);
    }
}
