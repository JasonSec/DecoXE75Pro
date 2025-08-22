package com.tplink.tpm5.component.more.vpn.view.server.config;

import android.view.View;
import android.widget.EditText;

public final /* synthetic */ class b0 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText f69882a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OpenVPNServerFragment f69883b;

    public /* synthetic */ b0(EditText editText, OpenVPNServerFragment openVPNServerFragment) {
        this.f69882a = editText;
        this.f69883b = openVPNServerFragment;
    }

    public final void onFocusChange(View view, boolean z10) {
        OpenVPNServerFragment.d5(this.f69882a, this.f69883b, view, z10);
    }
}
