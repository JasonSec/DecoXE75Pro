package com.tplink.tpm5.component.more.vpn.view.server.detail;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class m0 implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ClientIPAddressFragment f70031a;

    public /* synthetic */ m0(ClientIPAddressFragment clientIPAddressFragment) {
        this.f70031a = clientIPAddressFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return ClientIPAddressFragment.J3(this.f70031a, textView, i10, keyEvent);
    }
}
