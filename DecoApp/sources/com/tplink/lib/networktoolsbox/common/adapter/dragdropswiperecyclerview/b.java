package com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview;

import android.view.MotionEvent;
import android.view.View;
import com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeAdapter;

public final /* synthetic */ class b implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DragDropSwipeAdapter.a f53889a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DragDropSwipeAdapter f53890b;

    public /* synthetic */ b(DragDropSwipeAdapter.a aVar, DragDropSwipeAdapter dragDropSwipeAdapter) {
        this.f53889a = aVar;
        this.f53890b = dragDropSwipeAdapter;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return DragDropSwipeAdapter.k0(this.f53889a, this.f53890b, view, motionEvent);
    }
}
