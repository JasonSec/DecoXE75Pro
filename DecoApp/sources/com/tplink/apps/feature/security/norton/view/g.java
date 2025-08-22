package com.tplink.apps.feature.security.norton.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class g implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MacAddressLookupActivity f39848a;

    public /* synthetic */ g(MacAddressLookupActivity macAddressLookupActivity) {
        this.f39848a = macAddressLookupActivity;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return MacAddressLookupActivity.Q2(this.f39848a, textView, i10, keyEvent);
    }
}
