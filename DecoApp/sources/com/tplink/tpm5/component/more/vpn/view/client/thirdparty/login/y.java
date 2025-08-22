package com.tplink.tpm5.component.more.vpn.view.client.thirdparty.login;

import android.view.View;
import android.widget.EditText;

public final /* synthetic */ class y implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText f69799a;

    public /* synthetic */ y(EditText editText) {
        this.f69799a = editText;
    }

    public final void onFocusChange(View view, boolean z10) {
        SurfSharkMfaFragment.h4(this.f69799a, view, z10);
    }
}
