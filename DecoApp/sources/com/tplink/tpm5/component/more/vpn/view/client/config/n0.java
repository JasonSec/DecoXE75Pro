package com.tplink.tpm5.component.more.vpn.view.client.config;

import android.view.View;
import android.widget.EditText;

public final /* synthetic */ class n0 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText f69590a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WireGuardFragment f69591b;

    public /* synthetic */ n0(EditText editText, WireGuardFragment wireGuardFragment) {
        this.f69590a = editText;
        this.f69591b = wireGuardFragment;
    }

    public final void onFocusChange(View view, boolean z10) {
        WireGuardFragment.l6(this.f69590a, this.f69591b, view, z10);
    }
}
