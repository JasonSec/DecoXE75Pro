package com.tplink.tpm5.component.more.usb.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class d implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AccessAuthenticationActivity f65710a;

    public /* synthetic */ d(AccessAuthenticationActivity accessAuthenticationActivity) {
        this.f65710a = accessAuthenticationActivity;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f65710a.C2(textView, i10, keyEvent);
    }
}
