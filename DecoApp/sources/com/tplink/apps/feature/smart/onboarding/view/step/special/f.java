package com.tplink.apps.feature.smart.onboarding.view.step.special;

import android.view.MotionEvent;
import android.view.View;

public final /* synthetic */ class f implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MatterPayloadInputFragment f41611a;

    public /* synthetic */ f(MatterPayloadInputFragment matterPayloadInputFragment) {
        this.f41611a = matterPayloadInputFragment;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return MatterPayloadInputFragment.H1(this.f41611a, view, motionEvent);
    }
}
