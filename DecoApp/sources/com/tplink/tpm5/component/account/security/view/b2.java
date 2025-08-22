package com.tplink.tpm5.component.account.security.view;

import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.TextView;

public final /* synthetic */ class b2 implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VerificationCodeFragment f58846a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EditText f58847b;

    public /* synthetic */ b2(VerificationCodeFragment verificationCodeFragment, EditText editText) {
        this.f58846a = verificationCodeFragment;
        this.f58847b = editText;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f58846a.q4(this.f58847b, textView, i10, keyEvent);
    }
}
