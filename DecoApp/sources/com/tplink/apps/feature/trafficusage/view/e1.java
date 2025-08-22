package com.tplink.apps.feature.trafficusage.view;

import android.view.MotionEvent;
import android.view.View;

public final /* synthetic */ class e1 implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TrafficUsageInfoFragment f43307a;

    public /* synthetic */ e1(TrafficUsageInfoFragment trafficUsageInfoFragment) {
        this.f43307a = trafficUsageInfoFragment;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return TrafficUsageInfoFragment.P2(this.f43307a, view, motionEvent);
    }
}
