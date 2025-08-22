package com.tplink.tpm5.component.more.wan.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class z3 implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WanPPPoEAdvancedActivity f70772a;

    public /* synthetic */ z3(WanPPPoEAdvancedActivity wanPPPoEAdvancedActivity) {
        this.f70772a = wanPPPoEAdvancedActivity;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f70772a.u2(textView, i10, keyEvent);
    }
}
