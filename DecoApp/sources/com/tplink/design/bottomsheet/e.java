package com.tplink.design.bottomsheet;

import android.view.View;

public final /* synthetic */ class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPModalBottomSheet f46099a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f46100b;

    public /* synthetic */ e(TPModalBottomSheet tPModalBottomSheet, View view) {
        this.f46099a = tPModalBottomSheet;
        this.f46100b = view;
    }

    public final void run() {
        TPModalBottomSheet.J1(this.f46099a, this.f46100b);
    }
}
