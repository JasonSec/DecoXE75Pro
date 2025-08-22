package com.tplink.tpm5.component.account.security.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class e0 implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LoginVerificationCodeFragment f58859a;

    public /* synthetic */ e0(LoginVerificationCodeFragment loginVerificationCodeFragment) {
        this.f58859a = loginVerificationCodeFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f58859a.s4(textView, i10, keyEvent);
    }
}
