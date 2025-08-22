package com.tplink.tpm5.component.account.security.view;

import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;

public final /* synthetic */ class d2 implements View.OnKeyListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText f58857a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EditText f58858b;

    public /* synthetic */ d2(EditText editText, EditText editText2) {
        this.f58857a = editText;
        this.f58858b = editText2;
    }

    public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
        return VerificationCodeFragment.p4(this.f58857a, this.f58858b, view, i10, keyEvent);
    }
}
