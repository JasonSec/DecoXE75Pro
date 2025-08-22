package com.tplink.design.picker.internal;

final class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final TPLoopView f46581a;

    f(TPLoopView tPLoopView) {
        this.f46581a = tPLoopView;
    }

    public final void run() {
        TPLoopView tPLoopView = this.f46581a;
        tPLoopView.f46549e.a(tPLoopView.getSelectedItemPosition());
    }
}
