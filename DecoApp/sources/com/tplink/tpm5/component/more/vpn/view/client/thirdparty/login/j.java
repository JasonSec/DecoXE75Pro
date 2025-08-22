package com.tplink.tpm5.component.more.vpn.view.client.thirdparty.login;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class j implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ NordVpnLoginFragment f69784a;

    public /* synthetic */ j(NordVpnLoginFragment nordVpnLoginFragment) {
        this.f69784a = nordVpnLoginFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return NordVpnLoginFragment.r4(this.f69784a, textView, i10, keyEvent);
    }
}
