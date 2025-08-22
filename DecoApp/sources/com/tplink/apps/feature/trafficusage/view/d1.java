package com.tplink.apps.feature.trafficusage.view;

import android.view.MotionEvent;
import android.view.View;

public final /* synthetic */ class d1 implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TrafficUsageInfoFragment f43305a;

    public /* synthetic */ d1(TrafficUsageInfoFragment trafficUsageInfoFragment) {
        this.f43305a = trafficUsageInfoFragment;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return TrafficUsageInfoFragment.O2(this.f43305a, view, motionEvent);
    }
}
