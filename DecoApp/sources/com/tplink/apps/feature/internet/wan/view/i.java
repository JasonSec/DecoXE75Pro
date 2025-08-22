package com.tplink.apps.feature.internet.wan.view;

import android.view.View;
import android.widget.EditText;

public final /* synthetic */ class i implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText f31559a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ InternetDnsAddressFragment f31560b;

    public /* synthetic */ i(EditText editText, InternetDnsAddressFragment internetDnsAddressFragment) {
        this.f31559a = editText;
        this.f31560b = internetDnsAddressFragment;
    }

    public final void onFocusChange(View view, boolean z10) {
        InternetDnsAddressFragment.W3(this.f31559a, this.f31560b, view, z10);
    }
}
