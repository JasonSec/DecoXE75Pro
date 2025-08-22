package com.tplink.tpm5.component.more.vpn.view.client.thirdparty.login;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class e implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IpVanishLoginFragment f69773a;

    public /* synthetic */ e(IpVanishLoginFragment ipVanishLoginFragment) {
        this.f69773a = ipVanishLoginFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return IpVanishLoginFragment.t4(this.f69773a, textView, i10, keyEvent);
    }
}
