package com.tplink.tpm5.component.more.vpn.view.client.config;

import android.view.View;
import android.widget.EditText;

public final /* synthetic */ class l0 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText f69583a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WireGuardFragment f69584b;

    public /* synthetic */ l0(EditText editText, WireGuardFragment wireGuardFragment) {
        this.f69583a = editText;
        this.f69584b = wireGuardFragment;
    }

    public final void onFocusChange(View view, boolean z10) {
        WireGuardFragment.S5(this.f69583a, this.f69584b, view, z10);
    }
}
