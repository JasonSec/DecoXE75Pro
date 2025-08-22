package com.tplink.tpm5.component.more.vpn.view.server.config;

import android.view.View;
import android.widget.EditText;

public final /* synthetic */ class k implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText f69912a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OpenVPNServerFragment f69913b;

    public /* synthetic */ k(EditText editText, OpenVPNServerFragment openVPNServerFragment) {
        this.f69912a = editText;
        this.f69913b = openVPNServerFragment;
    }

    public final void onFocusChange(View view, boolean z10) {
        OpenVPNServerFragment.e5(this.f69912a, this.f69913b, view, z10);
    }
}
