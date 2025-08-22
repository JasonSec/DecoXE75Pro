package com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

public final /* synthetic */ class a implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f53887a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ GestureDetector f53888b;

    public /* synthetic */ a(View view, GestureDetector gestureDetector) {
        this.f53887a = view;
        this.f53888b = gestureDetector;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return DragDropSwipeAdapter.m0(this.f53887a, this.f53888b, view, motionEvent);
    }
}
