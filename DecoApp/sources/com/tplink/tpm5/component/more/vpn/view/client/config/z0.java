package com.tplink.tpm5.component.more.vpn.view.client.config;

import android.view.View;
import android.widget.EditText;

public final /* synthetic */ class z0 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText f69619a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WireGuardFragment f69620b;

    public /* synthetic */ z0(EditText editText, WireGuardFragment wireGuardFragment) {
        this.f69619a = editText;
        this.f69620b = wireGuardFragment;
    }

    public final void onFocusChange(View view, boolean z10) {
        WireGuardFragment.W5(this.f69619a, this.f69620b, view, z10);
    }
}
