package com.tplink.tpm5.component.more.vpn.view.client.config;

import android.view.View;
import android.widget.EditText;

public final /* synthetic */ class j0 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText f69576a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WireGuardFragment f69577b;

    public /* synthetic */ j0(EditText editText, WireGuardFragment wireGuardFragment) {
        this.f69576a = editText;
        this.f69577b = wireGuardFragment;
    }

    public final void onFocusChange(View view, boolean z10) {
        WireGuardFragment.t6(this.f69576a, this.f69577b, view, z10);
    }
}
