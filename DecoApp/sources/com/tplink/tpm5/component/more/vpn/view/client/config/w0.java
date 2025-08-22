package com.tplink.tpm5.component.more.vpn.view.client.config;

import android.view.View;
import android.widget.EditText;

public final /* synthetic */ class w0 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText f69611a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WireGuardFragment f69612b;

    public /* synthetic */ w0(EditText editText, WireGuardFragment wireGuardFragment) {
        this.f69611a = editText;
        this.f69612b = wireGuardFragment;
    }

    public final void onFocusChange(View view, boolean z10) {
        WireGuardFragment.n6(this.f69611a, this.f69612b, view, z10);
    }
}
