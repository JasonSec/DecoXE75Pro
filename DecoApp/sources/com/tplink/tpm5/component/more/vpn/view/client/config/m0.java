package com.tplink.tpm5.component.more.vpn.view.client.config;

import android.view.View;
import android.widget.EditText;

public final /* synthetic */ class m0 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText f69587a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WireGuardFragment f69588b;

    public /* synthetic */ m0(EditText editText, WireGuardFragment wireGuardFragment) {
        this.f69587a = editText;
        this.f69588b = wireGuardFragment;
    }

    public final void onFocusChange(View view, boolean z10) {
        WireGuardFragment.p6(this.f69587a, this.f69588b, view, z10);
    }
}
