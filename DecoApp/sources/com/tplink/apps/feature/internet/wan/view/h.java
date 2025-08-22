package com.tplink.apps.feature.internet.wan.view;

import android.view.View;
import android.widget.EditText;

public final /* synthetic */ class h implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText f31554a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ InternetDnsAddressFragment f31555b;

    public /* synthetic */ h(EditText editText, InternetDnsAddressFragment internetDnsAddressFragment) {
        this.f31554a = editText;
        this.f31555b = internetDnsAddressFragment;
    }

    public final void onFocusChange(View view, boolean z10) {
        InternetDnsAddressFragment.V3(this.f31554a, this.f31555b, view, z10);
    }
}
