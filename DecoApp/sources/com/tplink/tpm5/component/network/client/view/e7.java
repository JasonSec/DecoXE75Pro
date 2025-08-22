package com.tplink.tpm5.component.network.client.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class e7 implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ClientSpeedLimitCustomFragment f72715a;

    public /* synthetic */ e7(ClientSpeedLimitCustomFragment clientSpeedLimitCustomFragment) {
        this.f72715a = clientSpeedLimitCustomFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f72715a.N3(textView, i10, keyEvent);
    }
}
