package com.tplink.design.bottomsheet;

import android.view.View;
import android.widget.FrameLayout;

public final /* synthetic */ class h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f46103a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f46104b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f46105c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Integer f46106d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Integer f46107e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ FrameLayout f46108f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ TPModalBottomSheet f46109g;

    public /* synthetic */ h(View view, int i10, int i11, Integer num, Integer num2, FrameLayout frameLayout, TPModalBottomSheet tPModalBottomSheet) {
        this.f46103a = view;
        this.f46104b = i10;
        this.f46105c = i11;
        this.f46106d = num;
        this.f46107e = num2;
        this.f46108f = frameLayout;
        this.f46109g = tPModalBottomSheet;
    }

    public final void run() {
        TPModalBottomSheet.E1(this.f46103a, this.f46104b, this.f46105c, this.f46106d, this.f46107e, this.f46108f, this.f46109g);
    }
}
