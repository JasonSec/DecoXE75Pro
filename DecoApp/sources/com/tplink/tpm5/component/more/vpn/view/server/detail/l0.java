package com.tplink.tpm5.component.more.vpn.view.server.detail;

import android.view.View;
import android.widget.EditText;

public final /* synthetic */ class l0 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText f70028a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ClientIPAddressFragment f70029b;

    public /* synthetic */ l0(EditText editText, ClientIPAddressFragment clientIPAddressFragment) {
        this.f70028a = editText;
        this.f70029b = clientIPAddressFragment;
    }

    public final void onFocusChange(View view, boolean z10) {
        ClientIPAddressFragment.I3(this.f70028a, this.f70029b, view, z10);
    }
}
