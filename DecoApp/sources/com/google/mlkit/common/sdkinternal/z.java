package com.google.mlkit.common.sdkinternal;

import java.util.Deque;

public final /* synthetic */ class z implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Runnable f26510a;

    public /* synthetic */ z(Runnable runnable) {
        this.f26510a = runnable;
    }

    public final void run() {
        k.c((Deque) k.f26382b.get(), this.f26510a);
    }
}
