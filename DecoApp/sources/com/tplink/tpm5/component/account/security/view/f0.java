package com.tplink.tpm5.component.account.security.view;

import android.view.View;
import android.widget.EditText;

public final /* synthetic */ class f0 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText f58864a;

    public /* synthetic */ f0(EditText editText) {
        this.f58864a = editText;
    }

    public final void onFocusChange(View view, boolean z10) {
        LoginVerificationCodeFragment.w4(this.f58864a, view, z10);
    }
}
