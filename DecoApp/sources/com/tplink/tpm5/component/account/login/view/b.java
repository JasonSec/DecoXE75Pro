package com.tplink.tpm5.component.account.login.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class b implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AccountPasswordResetActivity f58595a;

    public /* synthetic */ b(AccountPasswordResetActivity accountPasswordResetActivity) {
        this.f58595a = accountPasswordResetActivity;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f58595a.z2(textView, i10, keyEvent);
    }
}
