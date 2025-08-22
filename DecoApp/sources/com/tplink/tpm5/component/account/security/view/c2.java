package com.tplink.tpm5.component.account.security.view;

import android.view.View;
import android.widget.EditText;

public final /* synthetic */ class c2 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText f58851a;

    public /* synthetic */ c2(EditText editText) {
        this.f58851a = editText;
    }

    public final void onFocusChange(View view, boolean z10) {
        VerificationCodeFragment.r4(this.f58851a, view, z10);
    }
}
