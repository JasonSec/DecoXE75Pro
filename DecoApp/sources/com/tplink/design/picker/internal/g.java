package com.tplink.design.picker.internal;

final class g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    int f46582a = Integer.MAX_VALUE;

    /* renamed from: b  reason: collision with root package name */
    int f46583b = 0;

    /* renamed from: c  reason: collision with root package name */
    int f46584c;

    /* renamed from: d  reason: collision with root package name */
    final TPLoopView f46585d;

    g(TPLoopView tPLoopView, int i10) {
        this.f46585d = tPLoopView;
        this.f46584c = i10;
    }

    public final void run() {
        if (this.f46582a == Integer.MAX_VALUE) {
            this.f46582a = this.f46584c;
        }
        int i10 = this.f46582a;
        int i11 = (int) (((float) i10) * 0.1f);
        this.f46583b = i11;
        if (i11 == 0) {
            this.f46583b = i10 < 0 ? -1 : 1;
        }
        if (Math.abs(i10) <= 0) {
            this.f46585d.a();
            this.f46585d.f46547c.sendEmptyMessage(3000);
            return;
        }
        TPLoopView tPLoopView = this.f46585d;
        tPLoopView.f46565u += this.f46583b;
        tPLoopView.f46547c.sendEmptyMessage(1000);
        this.f46582a -= this.f46583b;
    }
}
