package com.tplink.tpm5.component.more.datasetting.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class y implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DataSettingInputFragment f62382a;

    public /* synthetic */ y(DataSettingInputFragment dataSettingInputFragment) {
        this.f62382a = dataSettingInputFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f62382a.H3(textView, i10, keyEvent);
    }
}
