package com.tplink.tpm5.component.more.vpn.view.server.config;

import android.view.View;
import android.widget.EditText;

public final /* synthetic */ class p1 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText f69930a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WireGuardVPNBaseFragment f69931b;

    public /* synthetic */ p1(EditText editText, WireGuardVPNBaseFragment wireGuardVPNBaseFragment) {
        this.f69930a = editText;
        this.f69931b = wireGuardVPNBaseFragment;
    }

    public final void onFocusChange(View view, boolean z10) {
        WireGuardVPNBaseFragment.I5(this.f69930a, this.f69931b, view, z10);
    }
}
