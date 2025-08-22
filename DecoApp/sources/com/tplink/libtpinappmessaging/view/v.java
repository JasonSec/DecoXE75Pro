package com.tplink.libtpinappmessaging.view;

import androidx.core.widget.NestedScrollView;

public final /* synthetic */ class v implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPFunctionRateCardView f55900a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ NestedScrollView f55901b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f55902c;

    public /* synthetic */ v(TPFunctionRateCardView tPFunctionRateCardView, NestedScrollView nestedScrollView, boolean z10) {
        this.f55900a = tPFunctionRateCardView;
        this.f55901b = nestedScrollView;
        this.f55902c = z10;
    }

    public final void run() {
        this.f55900a.j0(this.f55901b, this.f55902c);
    }
}
