package com.tplink.tpm5.component.more.vpn.view.server.detail;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class d implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AccountItemFragment f70011a;

    public /* synthetic */ d(AccountItemFragment accountItemFragment) {
        this.f70011a = accountItemFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return AccountItemFragment.r4(this.f70011a, textView, i10, keyEvent);
    }
}
