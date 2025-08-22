package com.tplink.apps.feature.security.homeshield.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class c implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AllowListAddByMacAddressFragment f39329a;

    public /* synthetic */ c(AllowListAddByMacAddressFragment allowListAddByMacAddressFragment) {
        this.f39329a = allowListAddByMacAddressFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f39329a.P3(textView, i10, keyEvent);
    }
}
