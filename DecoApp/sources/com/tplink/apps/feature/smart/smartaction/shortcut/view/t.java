package com.tplink.apps.feature.smart.smartaction.shortcut.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class t implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SmartShortcutNameFragment f42788a;

    public /* synthetic */ t(SmartShortcutNameFragment smartShortcutNameFragment) {
        this.f42788a = smartShortcutNameFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f42788a.O3(textView, i10, keyEvent);
    }
}
