package com.tplink.tpm5.component.antivirus.tm.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class n0 implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SecurityWhitelistEditFragment f60014a;

    public /* synthetic */ n0(SecurityWhitelistEditFragment securityWhitelistEditFragment) {
        this.f60014a = securityWhitelistEditFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f60014a.B3(textView, i10, keyEvent);
    }
}
