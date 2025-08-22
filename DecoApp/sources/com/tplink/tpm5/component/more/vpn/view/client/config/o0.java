package com.tplink.tpm5.component.more.vpn.view.client.config;

import android.view.View;
import android.widget.EditText;

public final /* synthetic */ class o0 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText f69594a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WireGuardFragment f69595b;

    public /* synthetic */ o0(EditText editText, WireGuardFragment wireGuardFragment) {
        this.f69594a = editText;
        this.f69595b = wireGuardFragment;
    }

    public final void onFocusChange(View view, boolean z10) {
        WireGuardFragment.c6(this.f69594a, this.f69595b, view, z10);
    }
}
