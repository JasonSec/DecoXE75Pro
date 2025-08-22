package com.tplink.tpm5.component.more.wireless.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class uc implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WirelessSettingFragment f71595a;

    public /* synthetic */ uc(WirelessSettingFragment wirelessSettingFragment) {
        this.f71595a = wirelessSettingFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f71595a.u2(textView, i10, keyEvent);
    }
}
