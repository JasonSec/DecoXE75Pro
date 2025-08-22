package com.tplink.tpm5.component.more.voip.telephonenumber.view;

import android.content.DialogInterface;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean;

public final /* synthetic */ class m implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TelephoneNumberFragment f69031a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PhoneNumberBean f69032b;

    public /* synthetic */ m(TelephoneNumberFragment telephoneNumberFragment, PhoneNumberBean phoneNumberBean) {
        this.f69031a = telephoneNumberFragment;
        this.f69032b = phoneNumberBean;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f69031a.L5(this.f69032b, dialogInterface, i10);
    }
}
