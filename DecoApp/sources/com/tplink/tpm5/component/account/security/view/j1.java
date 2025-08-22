package com.tplink.tpm5.component.account.security.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class j1 implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SetNewEmailFragment f58884a;

    public /* synthetic */ j1(SetNewEmailFragment setNewEmailFragment) {
        this.f58884a = setNewEmailFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f58884a.z3(textView, i10, keyEvent);
    }
}
