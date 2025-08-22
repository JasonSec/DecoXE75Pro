package com.tplink.tpm5.component.more.vpn.view.server.config;

import android.view.View;
import android.widget.EditText;

public final /* synthetic */ class y implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText f69953a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OpenVPNServerFragment f69954b;

    public /* synthetic */ y(EditText editText, OpenVPNServerFragment openVPNServerFragment) {
        this.f69953a = editText;
        this.f69954b = openVPNServerFragment;
    }

    public final void onFocusChange(View view, boolean z10) {
        OpenVPNServerFragment.a5(this.f69953a, this.f69954b, view, z10);
    }
}
