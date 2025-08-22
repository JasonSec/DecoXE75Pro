package com.tplink.tpm5.component.more.vpn.view.server.config;

import android.view.View;
import android.widget.EditText;

public final /* synthetic */ class e0 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText f69893a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PPTPVPNServerFragment f69894b;

    public /* synthetic */ e0(EditText editText, PPTPVPNServerFragment pPTPVPNServerFragment) {
        this.f69893a = editText;
        this.f69894b = pPTPVPNServerFragment;
    }

    public final void onFocusChange(View view, boolean z10) {
        PPTPVPNServerFragment.y4(this.f69893a, this.f69894b, view, z10);
    }
}
