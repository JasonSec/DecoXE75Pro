package com.tplink.apps.feature.trafficusage.view;

import android.view.MotionEvent;
import android.view.View;

public final /* synthetic */ class t implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TrafficUsageClientInfoFragment f43341a;

    public /* synthetic */ t(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment) {
        this.f43341a = trafficUsageClientInfoFragment;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return TrafficUsageClientInfoFragment.e3(this.f43341a, view, motionEvent);
    }
}
