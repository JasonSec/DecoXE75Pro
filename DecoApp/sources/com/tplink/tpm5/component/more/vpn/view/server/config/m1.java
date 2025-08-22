package com.tplink.tpm5.component.more.vpn.view.server.config;

import android.view.View;
import android.widget.EditText;

public final /* synthetic */ class m1 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText f69921a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WireGuardVPNBaseFragment f69922b;

    public /* synthetic */ m1(EditText editText, WireGuardVPNBaseFragment wireGuardVPNBaseFragment) {
        this.f69921a = editText;
        this.f69922b = wireGuardVPNBaseFragment;
    }

    public final void onFocusChange(View view, boolean z10) {
        WireGuardVPNBaseFragment.K5(this.f69921a, this.f69922b, view, z10);
    }
}
