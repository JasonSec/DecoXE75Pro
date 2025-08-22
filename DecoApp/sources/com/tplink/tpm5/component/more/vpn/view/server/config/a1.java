package com.tplink.tpm5.component.more.vpn.view.server.config;

import android.view.View;
import android.widget.EditText;

public final /* synthetic */ class a1 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText f69879a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WireGuardVPNBaseFragment f69880b;

    public /* synthetic */ a1(EditText editText, WireGuardVPNBaseFragment wireGuardVPNBaseFragment) {
        this.f69879a = editText;
        this.f69880b = wireGuardVPNBaseFragment;
    }

    public final void onFocusChange(View view, boolean z10) {
        WireGuardVPNBaseFragment.N5(this.f69879a, this.f69880b, view, z10);
    }
}
