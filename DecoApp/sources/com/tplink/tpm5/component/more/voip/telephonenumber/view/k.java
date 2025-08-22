package com.tplink.tpm5.component.more.voip.telephonenumber.view;

import android.content.DialogInterface;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean;

public final /* synthetic */ class k implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TelephoneNumberActivity f69028a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PhoneNumberBean f69029b;

    public /* synthetic */ k(TelephoneNumberActivity telephoneNumberActivity, PhoneNumberBean phoneNumberBean) {
        this.f69028a = telephoneNumberActivity;
        this.f69029b = phoneNumberBean;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f69028a.C2(this.f69029b, dialogInterface, i10);
    }
}
