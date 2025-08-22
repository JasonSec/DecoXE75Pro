package com.tplink.tpm5.component.more.ddns.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class u implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DDNSV3Fragment f62481a;

    public /* synthetic */ u(DDNSV3Fragment dDNSV3Fragment) {
        this.f62481a = dDNSV3Fragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f62481a.t2(textView, i10, keyEvent);
    }
}
