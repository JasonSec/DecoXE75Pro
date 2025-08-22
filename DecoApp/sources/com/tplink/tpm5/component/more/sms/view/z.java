package com.tplink.tpm5.component.more.sms.view;

import android.content.DialogInterface;
import com.tplink.tpm5.component.more.sms.repository.bo.SmsV2Bean;

public final /* synthetic */ class z implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SmsV2DetailActivity f65118a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SmsV2Bean f65119b;

    public /* synthetic */ z(SmsV2DetailActivity smsV2DetailActivity, SmsV2Bean smsV2Bean) {
        this.f65118a = smsV2DetailActivity;
        this.f65119b = smsV2Bean;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f65118a.c3(this.f65119b, dialogInterface, i10);
    }
}
