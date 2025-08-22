package com.tplink.tpm5.component.more.avs.view;

import android.content.DialogInterface;

public final /* synthetic */ class j implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AvsDeviceActivity f61258a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f61259b;

    public /* synthetic */ j(AvsDeviceActivity avsDeviceActivity, String str) {
        this.f61258a = avsDeviceActivity;
        this.f61259b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f61258a.K2(this.f61259b, dialogInterface, i10);
    }
}
