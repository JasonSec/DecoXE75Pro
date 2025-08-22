package com.tplink.tpm5.component.more.wireless.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class u0 implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CaptivePortalDetailActivity f71583a;

    public /* synthetic */ u0(CaptivePortalDetailActivity captivePortalDetailActivity) {
        this.f71583a = captivePortalDetailActivity;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f71583a.P2(textView, i10, keyEvent);
    }
}
