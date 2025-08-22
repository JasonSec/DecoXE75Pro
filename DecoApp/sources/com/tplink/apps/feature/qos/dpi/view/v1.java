package com.tplink.apps.feature.qos.dpi.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class v1 implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DpiQosSceneInfoFragment f38668a;

    public /* synthetic */ v1(DpiQosSceneInfoFragment dpiQosSceneInfoFragment) {
        this.f38668a = dpiQosSceneInfoFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return DpiQosSceneInfoFragment.K1(this.f38668a, textView, i10, keyEvent);
    }
}
