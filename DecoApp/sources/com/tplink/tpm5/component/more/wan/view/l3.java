package com.tplink.tpm5.component.more.wan.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class l3 implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WanDnsAddressActivity f70701a;

    public /* synthetic */ l3(WanDnsAddressActivity wanDnsAddressActivity) {
        this.f70701a = wanDnsAddressActivity;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f70701a.M2(textView, i10, keyEvent);
    }
}
