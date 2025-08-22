package com.tplink.apps.feature.smart.management.client.view;

import android.view.MotionEvent;
import android.view.View;

public final /* synthetic */ class e1 implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SmartClientLightStripLengthActivity f40280a;

    public /* synthetic */ e1(SmartClientLightStripLengthActivity smartClientLightStripLengthActivity) {
        this.f40280a = smartClientLightStripLengthActivity;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f40280a.y2(view, motionEvent);
    }
}
