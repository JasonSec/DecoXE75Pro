package com.tplink.tpm5.component.more.datasetting.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class u implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DataSettingAlertActivity f62378a;

    public /* synthetic */ u(DataSettingAlertActivity dataSettingAlertActivity) {
        this.f62378a = dataSettingAlertActivity;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f62378a.F2(textView, i10, keyEvent);
    }
}
