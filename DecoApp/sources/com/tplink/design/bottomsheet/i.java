package com.tplink.design.bottomsheet;

import android.view.View;
import android.widget.FrameLayout;
import androidx.core.widget.NestedScrollView;

public final /* synthetic */ class i implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f46110a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f46111b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Integer f46112c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ NestedScrollView f46113d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Integer f46114e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ FrameLayout f46115f;

    public /* synthetic */ i(View view, int i10, Integer num, NestedScrollView nestedScrollView, Integer num2, FrameLayout frameLayout) {
        this.f46110a = view;
        this.f46111b = i10;
        this.f46112c = num;
        this.f46113d = nestedScrollView;
        this.f46114e = num2;
        this.f46115f = frameLayout;
    }

    public final void run() {
        TPModalBottomSheet.G1(this.f46110a, this.f46111b, this.f46112c, this.f46113d, this.f46114e, this.f46115f);
    }
}
