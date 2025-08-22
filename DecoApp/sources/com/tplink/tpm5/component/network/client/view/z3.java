package com.tplink.tpm5.component.network.client.view;

import android.content.DialogInterface;

public final /* synthetic */ class z3 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ClientLinkPriorityActivity f72916a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f72917b;

    public /* synthetic */ z3(ClientLinkPriorityActivity clientLinkPriorityActivity, int i10) {
        this.f72916a = clientLinkPriorityActivity;
        this.f72917b = i10;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f72916a.E2(this.f72917b, dialogInterface, i10);
    }
}
