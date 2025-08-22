package com.tplink.tpm5.component.more.vpn.view.server.config;

import android.view.View;
import android.widget.EditText;

public final /* synthetic */ class e implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText f69891a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ L2TPVPNServerFragment f69892b;

    public /* synthetic */ e(EditText editText, L2TPVPNServerFragment l2TPVPNServerFragment) {
        this.f69891a = editText;
        this.f69892b = l2TPVPNServerFragment;
    }

    public final void onFocusChange(View view, boolean z10) {
        L2TPVPNServerFragment.E4(this.f69891a, this.f69892b, view, z10);
    }
}
