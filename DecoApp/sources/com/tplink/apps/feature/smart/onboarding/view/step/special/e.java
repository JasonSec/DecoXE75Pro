package com.tplink.apps.feature.smart.onboarding.view.step.special;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class e implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MatterPayloadInputFragment f41610a;

    public /* synthetic */ e(MatterPayloadInputFragment matterPayloadInputFragment) {
        this.f41610a = matterPayloadInputFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return MatterPayloadInputFragment.G1(this.f41610a, textView, i10, keyEvent);
    }
}
