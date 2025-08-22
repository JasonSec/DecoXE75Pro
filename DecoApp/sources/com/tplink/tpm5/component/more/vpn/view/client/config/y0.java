package com.tplink.tpm5.component.more.vpn.view.client.config;

import android.view.View;
import android.widget.EditText;

public final /* synthetic */ class y0 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText f69616a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WireGuardFragment f69617b;

    public /* synthetic */ y0(EditText editText, WireGuardFragment wireGuardFragment) {
        this.f69616a = editText;
        this.f69617b = wireGuardFragment;
    }

    public final void onFocusChange(View view, boolean z10) {
        WireGuardFragment.Y5(this.f69616a, this.f69617b, view, z10);
    }
}
