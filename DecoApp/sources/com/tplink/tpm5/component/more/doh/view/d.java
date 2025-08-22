package com.tplink.tpm5.component.more.doh.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class d implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DnsServerCustomFragment f62580a;

    public /* synthetic */ d(DnsServerCustomFragment dnsServerCustomFragment) {
        this.f62580a = dnsServerCustomFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f62580a.E3(textView, i10, keyEvent);
    }
}
