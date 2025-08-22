package com.tplink.tpm5.component.more.vpn.view.server.detail;

import android.view.View;
import android.widget.EditText;

public final /* synthetic */ class k0 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText f70026a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ClientIPAddressFragment f70027b;

    public /* synthetic */ k0(EditText editText, ClientIPAddressFragment clientIPAddressFragment) {
        this.f70026a = editText;
        this.f70027b = clientIPAddressFragment;
    }

    public final void onFocusChange(View view, boolean z10) {
        ClientIPAddressFragment.H3(this.f70026a, this.f70027b, view, z10);
    }
}
