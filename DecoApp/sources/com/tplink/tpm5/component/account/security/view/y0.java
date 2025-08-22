package com.tplink.tpm5.component.account.security.view;

import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.TextView;

public final /* synthetic */ class y0 implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LoginVerificationCodeFragment f58942a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EditText f58943b;

    public /* synthetic */ y0(LoginVerificationCodeFragment loginVerificationCodeFragment, EditText editText) {
        this.f58942a = loginVerificationCodeFragment;
        this.f58943b = editText;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f58942a.v4(this.f58943b, textView, i10, keyEvent);
    }
}
