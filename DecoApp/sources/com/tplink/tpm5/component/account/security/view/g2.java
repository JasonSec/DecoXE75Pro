package com.tplink.tpm5.component.account.security.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class g2 implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VerificationCodeFragment f58872a;

    public /* synthetic */ g2(VerificationCodeFragment verificationCodeFragment) {
        this.f58872a = verificationCodeFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f58872a.n4(textView, i10, keyEvent);
    }
}
