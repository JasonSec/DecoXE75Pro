package com.tplink.tpm5.component.more.lan.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class d implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DHCPServerSettingActivity f63634a;

    public /* synthetic */ d(DHCPServerSettingActivity dHCPServerSettingActivity) {
        this.f63634a = dHCPServerSettingActivity;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f63634a.R2(textView, i10, keyEvent);
    }
}
