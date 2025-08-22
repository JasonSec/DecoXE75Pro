package com.tplink.design.bottomsheet;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f46092a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f46093b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TPModalBottomSheet f46094c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Context f46095d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ FrameLayout f46096e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Integer f46097f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ Integer f46098g;

    public /* synthetic */ d(View view, int i10, TPModalBottomSheet tPModalBottomSheet, Context context, FrameLayout frameLayout, Integer num, Integer num2) {
        this.f46092a = view;
        this.f46093b = i10;
        this.f46094c = tPModalBottomSheet;
        this.f46095d = context;
        this.f46096e = frameLayout;
        this.f46097f = num;
        this.f46098g = num2;
    }

    public final void run() {
        TPModalBottomSheet.C1(this.f46092a, this.f46093b, this.f46094c, this.f46095d, this.f46096e, this.f46097f, this.f46098g);
    }
}
