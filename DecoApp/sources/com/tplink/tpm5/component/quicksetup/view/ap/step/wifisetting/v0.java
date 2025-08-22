package com.tplink.tpm5.component.quicksetup.view.ap.step.wifisetting;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class v0 implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshWifiSettingFragment f77819a;

    public /* synthetic */ v0(MeshWifiSettingFragment meshWifiSettingFragment) {
        this.f77819a = meshWifiSettingFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f77819a.Y2(textView, i10, keyEvent);
    }
}
