package com.tplink.apps.feature.security.norton.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class u1 implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PublicIpLookUpActivity f39891a;

    public /* synthetic */ u1(PublicIpLookUpActivity publicIpLookUpActivity) {
        this.f39891a = publicIpLookUpActivity;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return PublicIpLookUpActivity.X2(this.f39891a, textView, i10, keyEvent);
    }
}
