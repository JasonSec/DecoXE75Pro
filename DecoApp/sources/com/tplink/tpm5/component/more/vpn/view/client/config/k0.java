package com.tplink.tpm5.component.more.vpn.view.client.config;

import android.view.View;
import android.widget.EditText;

public final /* synthetic */ class k0 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText f69580a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WireGuardFragment f69581b;

    public /* synthetic */ k0(EditText editText, WireGuardFragment wireGuardFragment) {
        this.f69580a = editText;
        this.f69581b = wireGuardFragment;
    }

    public final void onFocusChange(View view, boolean z10) {
        WireGuardFragment.r6(this.f69580a, this.f69581b, view, z10);
    }
}
