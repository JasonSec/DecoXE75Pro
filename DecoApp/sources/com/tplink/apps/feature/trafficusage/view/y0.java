package com.tplink.apps.feature.trafficusage.view;

import android.view.MotionEvent;
import android.view.View;

public final /* synthetic */ class y0 implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TrafficUsageInfoFragment f43355a;

    public /* synthetic */ y0(TrafficUsageInfoFragment trafficUsageInfoFragment) {
        this.f43355a = trafficUsageInfoFragment;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return TrafficUsageInfoFragment.T2(this.f43355a, view, motionEvent);
    }
}
