package com.tplink.tpm5.component.more.firewall_ipv6.adapter;

import android.view.KeyEvent;
import android.widget.TextView;
import com.tplink.tpm5.component.more.firewall_ipv6.adapter.f;

public final /* synthetic */ class e implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f f62775a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ f.b f62776b;

    public /* synthetic */ e(f fVar, f.b bVar) {
        this.f62775a = fVar;
        this.f62776b = bVar;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f62775a.q(this.f62776b, textView, i10, keyEvent);
    }
}
