package com.tplink.tpm5.component.more.vpn.view.client.config;

import android.view.View;
import android.widget.EditText;

public final /* synthetic */ class x0 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText f69613a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WireGuardFragment f69614b;

    public /* synthetic */ x0(EditText editText, WireGuardFragment wireGuardFragment) {
        this.f69613a = editText;
        this.f69614b = wireGuardFragment;
    }

    public final void onFocusChange(View view, boolean z10) {
        WireGuardFragment.i6(this.f69613a, this.f69614b, view, z10);
    }
}
