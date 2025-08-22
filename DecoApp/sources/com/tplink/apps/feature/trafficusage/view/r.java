package com.tplink.apps.feature.trafficusage.view;

import android.view.MotionEvent;
import android.view.View;

public final /* synthetic */ class r implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TrafficUsageClientInfoFragment f43337a;

    public /* synthetic */ r(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment) {
        this.f43337a = trafficUsageClientInfoFragment;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return TrafficUsageClientInfoFragment.d3(this.f43337a, view, motionEvent);
    }
}
