package com.tplink.design.picker.internal;

import android.os.Handler;
import android.os.Message;
import com.tplink.design.picker.internal.TPLoopView;

final class c extends Handler {

    /* renamed from: b  reason: collision with root package name */
    public static final int f46577b = 1000;

    /* renamed from: c  reason: collision with root package name */
    public static final int f46578c = 2000;

    /* renamed from: d  reason: collision with root package name */
    public static final int f46579d = 3000;

    /* renamed from: a  reason: collision with root package name */
    final TPLoopView f46580a;

    c(TPLoopView tPLoopView) {
        this.f46580a = tPLoopView;
    }

    public final void handleMessage(Message message) {
        int i10 = message.what;
        if (i10 == 1000) {
            this.f46580a.invalidate();
        } else if (i10 == 2000) {
            this.f46580a.h(TPLoopView.ACTION.FLING);
        } else if (i10 == 3000) {
            this.f46580a.e();
        }
    }
}
