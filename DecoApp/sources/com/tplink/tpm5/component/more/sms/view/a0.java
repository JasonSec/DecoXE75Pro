package com.tplink.tpm5.component.more.sms.view;

import android.content.DialogInterface;

public final /* synthetic */ class a0 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SmsV2DetailActivity f65084a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f65085b;

    public /* synthetic */ a0(SmsV2DetailActivity smsV2DetailActivity, boolean z10) {
        this.f65084a = smsV2DetailActivity;
        this.f65085b = z10;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f65084a.b3(this.f65085b, dialogInterface, i10);
    }
}
