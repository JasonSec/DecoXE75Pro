package com.tplink.tpm5.component.more.vpn.view.client.config;

import android.view.View;
import android.widget.EditText;

public final /* synthetic */ class r implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText f69599a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ VPNServerBaseFragment f69600b;

    public /* synthetic */ r(EditText editText, VPNServerBaseFragment vPNServerBaseFragment) {
        this.f69599a = editText;
        this.f69600b = vPNServerBaseFragment;
    }

    public final void onFocusChange(View view, boolean z10) {
        VPNServerBaseFragment.F4(this.f69599a, this.f69600b, view, z10);
    }
}
