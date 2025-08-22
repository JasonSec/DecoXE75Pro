package com.tplink.apps.feature.smart.onboarding.view.step.special;

import android.view.MotionEvent;
import android.view.View;

public final /* synthetic */ class h implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MatterPayloadScanFragment f41613a;

    public /* synthetic */ h(MatterPayloadScanFragment matterPayloadScanFragment) {
        this.f41613a = matterPayloadScanFragment;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return MatterPayloadScanFragment.Z1(this.f41613a, view, motionEvent);
    }
}
