package com.tplink.tpm5.component.more.vpn.view.client.config;

import android.view.View;
import android.widget.EditText;

public final /* synthetic */ class t0 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText f69604a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WireGuardFragment f69605b;

    public /* synthetic */ t0(EditText editText, WireGuardFragment wireGuardFragment) {
        this.f69604a = editText;
        this.f69605b = wireGuardFragment;
    }

    public final void onFocusChange(View view, boolean z10) {
        WireGuardFragment.U5(this.f69604a, this.f69605b, view, z10);
    }
}
