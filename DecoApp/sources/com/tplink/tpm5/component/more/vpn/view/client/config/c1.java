package com.tplink.tpm5.component.more.vpn.view.client.config;

import android.view.View;
import android.widget.EditText;

public final /* synthetic */ class c1 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText f69564a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WireGuardFragment f69565b;

    public /* synthetic */ c1(EditText editText, WireGuardFragment wireGuardFragment) {
        this.f69564a = editText;
        this.f69565b = wireGuardFragment;
    }

    public final void onFocusChange(View view, boolean z10) {
        WireGuardFragment.a6(this.f69564a, this.f69565b, view, z10);
    }
}
