package com.tplink.design.bottomsheet;

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;

public final /* synthetic */ class b implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f46073a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FrameLayout f46074b;

    public /* synthetic */ b(c cVar, FrameLayout frameLayout) {
        this.f46073a = cVar;
        this.f46074b = frameLayout;
    }

    public final void onGlobalLayout() {
        c.L(this.f46073a, this.f46074b);
    }
}
