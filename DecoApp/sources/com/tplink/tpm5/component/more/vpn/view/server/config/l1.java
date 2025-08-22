package com.tplink.tpm5.component.more.vpn.view.server.config;

import android.view.View;
import android.widget.EditText;

public final /* synthetic */ class l1 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText f69917a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WireGuardVPNBaseFragment f69918b;

    public /* synthetic */ l1(EditText editText, WireGuardVPNBaseFragment wireGuardVPNBaseFragment) {
        this.f69917a = editText;
        this.f69918b = wireGuardVPNBaseFragment;
    }

    public final void onFocusChange(View view, boolean z10) {
        WireGuardVPNBaseFragment.F5(this.f69917a, this.f69918b, view, z10);
    }
}
