package com.tplink.tpm5.component.more.pin.view;

import android.content.DialogInterface;

public final /* synthetic */ class y implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PinVerifyFragment f64193a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Integer f64194b;

    public /* synthetic */ y(PinVerifyFragment pinVerifyFragment, Integer num) {
        this.f64193a = pinVerifyFragment;
        this.f64194b = num;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f64193a.S3(this.f64194b, dialogInterface, i10);
    }
}
