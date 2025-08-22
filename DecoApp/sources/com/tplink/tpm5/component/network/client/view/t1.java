package com.tplink.tpm5.component.network.client.view;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

public final /* synthetic */ class t1 implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ GestureDetector f72856a;

    public /* synthetic */ t1(GestureDetector gestureDetector) {
        this.f72856a = gestureDetector;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f72856a.onTouchEvent(motionEvent);
    }
}
