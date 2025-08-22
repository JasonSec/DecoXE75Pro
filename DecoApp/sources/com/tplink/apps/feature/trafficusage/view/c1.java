package com.tplink.apps.feature.trafficusage.view;

import android.view.MotionEvent;
import android.view.View;

public final /* synthetic */ class c1 implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TrafficUsageInfoFragment f43303a;

    public /* synthetic */ c1(TrafficUsageInfoFragment trafficUsageInfoFragment) {
        this.f43303a = trafficUsageInfoFragment;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return TrafficUsageInfoFragment.N2(this.f43303a, view, motionEvent);
    }
}
