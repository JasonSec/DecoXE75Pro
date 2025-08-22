package com.tplink.tpm5.component.account.security.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class s2 implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VerifyAccountFragment f58921a;

    public /* synthetic */ s2(VerifyAccountFragment verifyAccountFragment) {
        this.f58921a = verifyAccountFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f58921a.S3(textView, i10, keyEvent);
    }
}
