package com.tplink.tpm5.component.account.login.view;

import android.widget.CompoundButton;
import gk.qr;

public final /* synthetic */ class n implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ qr f58662a;

    public /* synthetic */ n(qr qrVar) {
        this.f58662a = qrVar;
    }

    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        this.f58662a.f84837e.setEnabled(z10);
    }
}
