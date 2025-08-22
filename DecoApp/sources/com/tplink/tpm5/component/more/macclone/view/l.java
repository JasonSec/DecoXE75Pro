package com.tplink.tpm5.component.more.macclone.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class l implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MacCloneSettingActivity f63795a;

    public /* synthetic */ l(MacCloneSettingActivity macCloneSettingActivity) {
        this.f63795a = macCloneSettingActivity;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f63795a.S2(textView, i10, keyEvent);
    }
}
