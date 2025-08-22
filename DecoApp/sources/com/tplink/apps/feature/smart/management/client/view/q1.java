package com.tplink.apps.feature.smart.management.client.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class q1 implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SmartClientNameSettingActivity f40337a;

    public /* synthetic */ q1(SmartClientNameSettingActivity smartClientNameSettingActivity) {
        this.f40337a = smartClientNameSettingActivity;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f40337a.w2(textView, i10, keyEvent);
    }
}
