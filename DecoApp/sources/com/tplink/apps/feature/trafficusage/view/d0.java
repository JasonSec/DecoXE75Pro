package com.tplink.apps.feature.trafficusage.view;

import android.view.MotionEvent;
import android.view.View;

public final /* synthetic */ class d0 implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TrafficUsageClientInfoFragment f43304a;

    public /* synthetic */ d0(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment) {
        this.f43304a = trafficUsageClientInfoFragment;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return TrafficUsageClientInfoFragment.h3(this.f43304a, view, motionEvent);
    }
}
