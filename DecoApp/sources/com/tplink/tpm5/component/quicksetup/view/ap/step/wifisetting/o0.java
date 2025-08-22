package com.tplink.tpm5.component.quicksetup.view.ap.step.wifisetting;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class o0 implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshWifiSettingFragment f77807a;

    public /* synthetic */ o0(MeshWifiSettingFragment meshWifiSettingFragment) {
        this.f77807a = meshWifiSettingFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f77807a.m3(textView, i10, keyEvent);
    }
}
