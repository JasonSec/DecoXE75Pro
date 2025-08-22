package com.tplink.apps.feature.internet.wan.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class n1 implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ InternetPPPoEAdvanceFragment f31581a;

    public /* synthetic */ n1(InternetPPPoEAdvanceFragment internetPPPoEAdvanceFragment) {
        this.f31581a = internetPPPoEAdvanceFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return InternetPPPoEAdvanceFragment.D3(this.f31581a, textView, i10, keyEvent);
    }
}
