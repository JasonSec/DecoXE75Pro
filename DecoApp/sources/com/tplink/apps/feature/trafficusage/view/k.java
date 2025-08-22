package com.tplink.apps.feature.trafficusage.view;

import android.view.MotionEvent;
import android.view.View;

public final /* synthetic */ class k implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TrafficUsageClientInfoFragment f43321a;

    public /* synthetic */ k(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment) {
        this.f43321a = trafficUsageClientInfoFragment;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return TrafficUsageClientInfoFragment.q3(this.f43321a, view, motionEvent);
    }
}
