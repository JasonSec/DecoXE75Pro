package com.tplink.apps.feature.trafficusage.view;

import android.view.MotionEvent;
import android.view.View;

public final /* synthetic */ class m implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TrafficUsageClientInfoFragment f43326a;

    public /* synthetic */ m(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment) {
        this.f43326a = trafficUsageClientInfoFragment;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return TrafficUsageClientInfoFragment.s3(this.f43326a, view, motionEvent);
    }
}
