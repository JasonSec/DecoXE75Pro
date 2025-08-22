package com.tplink.tpm5.component.more.vpn.view.server.config;

import android.view.View;
import android.widget.EditText;

public final /* synthetic */ class a0 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText f69877a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OpenVPNServerFragment f69878b;

    public /* synthetic */ a0(EditText editText, OpenVPNServerFragment openVPNServerFragment) {
        this.f69877a = editText;
        this.f69878b = openVPNServerFragment;
    }

    public final void onFocusChange(View view, boolean z10) {
        OpenVPNServerFragment.c5(this.f69877a, this.f69878b, view, z10);
    }
}
