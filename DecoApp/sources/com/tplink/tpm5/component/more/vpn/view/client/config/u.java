package com.tplink.tpm5.component.more.vpn.view.client.config;

import android.view.View;
import android.widget.EditText;

public final /* synthetic */ class u implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText f69606a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ VPNServerBaseFragment f69607b;

    public /* synthetic */ u(EditText editText, VPNServerBaseFragment vPNServerBaseFragment) {
        this.f69606a = editText;
        this.f69607b = vPNServerBaseFragment;
    }

    public final void onFocusChange(View view, boolean z10) {
        VPNServerBaseFragment.v4(this.f69606a, this.f69607b, view, z10);
    }
}
