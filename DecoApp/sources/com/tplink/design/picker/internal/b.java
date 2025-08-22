package com.tplink.design.picker.internal;

import android.view.GestureDetector;
import android.view.MotionEvent;

final class b extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: a  reason: collision with root package name */
    final TPLoopView f46576a;

    b(TPLoopView tPLoopView) {
        this.f46576a = tPLoopView;
    }

    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        this.f46576a.g(f11);
        return true;
    }
}
