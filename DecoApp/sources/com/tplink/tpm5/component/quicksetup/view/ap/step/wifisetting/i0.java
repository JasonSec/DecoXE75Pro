package com.tplink.tpm5.component.quicksetup.view.ap.step.wifisetting;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class i0 implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshWifiSettingFragment f77795a;

    public /* synthetic */ i0(MeshWifiSettingFragment meshWifiSettingFragment) {
        this.f77795a = meshWifiSettingFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f77795a.g3(textView, i10, keyEvent);
    }
}
