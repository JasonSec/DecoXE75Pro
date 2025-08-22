package com.tplink.tpm5.component.more.pin.view;

import android.content.DialogInterface;

public final /* synthetic */ class h implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ChangePinActivity f64174a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Integer f64175b;

    public /* synthetic */ h(ChangePinActivity changePinActivity, Integer num) {
        this.f64174a = changePinActivity;
        this.f64175b = num;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f64174a.M2(this.f64175b, dialogInterface, i10);
    }
}
