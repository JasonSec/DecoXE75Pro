package com.tplink.tpm5.component.more.ddns.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class d implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DDNSEditFragment f62448a;

    public /* synthetic */ d(DDNSEditFragment dDNSEditFragment) {
        this.f62448a = dDNSEditFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f62448a.O3(textView, i10, keyEvent);
    }
}
