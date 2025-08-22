package com.google.mlkit.common.sdkinternal;

import java.util.concurrent.ThreadFactory;

public final /* synthetic */ class y implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ThreadFactory f26509a;

    public /* synthetic */ y(ThreadFactory threadFactory) {
        this.f26509a = threadFactory;
    }

    public final Thread newThread(Runnable runnable) {
        return this.f26509a.newThread(new x(runnable));
    }
}
