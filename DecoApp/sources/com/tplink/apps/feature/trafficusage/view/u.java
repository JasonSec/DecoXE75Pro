package com.tplink.apps.feature.trafficusage.view;

import android.view.MotionEvent;
import android.view.View;

public final /* synthetic */ class u implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TrafficUsageClientInfoFragment f43343a;

    public /* synthetic */ u(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment) {
        this.f43343a = trafficUsageClientInfoFragment;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return TrafficUsageClientInfoFragment.f3(this.f43343a, view, motionEvent);
    }
}
