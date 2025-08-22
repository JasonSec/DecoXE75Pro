package com.tplink.tpm5.component.account.security.view;

import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;

public final /* synthetic */ class g0 implements View.OnKeyListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText f58868a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EditText f58869b;

    public /* synthetic */ g0(EditText editText, EditText editText2) {
        this.f58868a = editText;
        this.f58869b = editText2;
    }

    public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
        return LoginVerificationCodeFragment.u4(this.f58868a, this.f58869b, view, i10, keyEvent);
    }
}
