package com.tplink.apps.feature.trafficusage.view;

import android.view.MotionEvent;
import android.view.View;

public final /* synthetic */ class l implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TrafficUsageClientInfoFragment f43323a;

    public /* synthetic */ l(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment) {
        this.f43323a = trafficUsageClientInfoFragment;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return TrafficUsageClientInfoFragment.r3(this.f43323a, view, motionEvent);
    }
}
