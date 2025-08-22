package com.tplink.tpm5.component.network.qos.view;

import android.content.DialogInterface;

public final /* synthetic */ class c4 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ QosClientSelectFragment f74479a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f74480b;

    public /* synthetic */ c4(QosClientSelectFragment qosClientSelectFragment, String str) {
        this.f74479a = qosClientSelectFragment;
        this.f74480b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f74479a.J3(this.f74480b, dialogInterface, i10);
    }
}
