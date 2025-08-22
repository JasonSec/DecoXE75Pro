package com.tplink.tpm5.component.more.vpn.view.client.config;

import android.view.View;
import android.widget.EditText;

public final /* synthetic */ class m implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText f69585a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ VPNServerBaseFragment f69586b;

    public /* synthetic */ m(EditText editText, VPNServerBaseFragment vPNServerBaseFragment) {
        this.f69585a = editText;
        this.f69586b = vPNServerBaseFragment;
    }

    public final void onFocusChange(View view, boolean z10) {
        VPNServerBaseFragment.D4(this.f69585a, this.f69586b, view, z10);
    }
}
