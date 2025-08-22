package com.tplink.tpm5.component.more.vlan.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class f implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PPPoEAccountActivity f65873a;

    public /* synthetic */ f(PPPoEAccountActivity pPPoEAccountActivity) {
        this.f65873a = pPPoEAccountActivity;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f65873a.v2(textView, i10, keyEvent);
    }
}
