package com.tplink.apps.feature.trafficusage.view;

import android.view.MotionEvent;
import android.view.View;

public final /* synthetic */ class j implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TrafficUsageClientInfoFragment f43318a;

    public /* synthetic */ j(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment) {
        this.f43318a = trafficUsageClientInfoFragment;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return TrafficUsageClientInfoFragment.p3(this.f43318a, view, motionEvent);
    }
}
