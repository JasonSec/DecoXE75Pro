package io.reactivex.internal.schedulers;

import io.reactivex.annotations.NonNull;
import io.reactivex.h0;
import java.util.concurrent.ThreadFactory;

public final class f extends h0 {

    /* renamed from: b  reason: collision with root package name */
    private static final String f90252b = "RxNewThreadScheduler";

    /* renamed from: c  reason: collision with root package name */
    private static final RxThreadFactory f90253c = new RxThreadFactory(f90252b, Math.max(1, Math.min(10, Integer.getInteger(f90254d, 5).intValue())));

    /* renamed from: d  reason: collision with root package name */
    private static final String f90254d = "rx2.newthread-priority";

    /* renamed from: a  reason: collision with root package name */
    final ThreadFactory f90255a;

    public f() {
        this(f90253c);
    }

    public f(ThreadFactory threadFactory) {
        this.f90255a = threadFactory;
    }

    @NonNull
    public h0.c createWorker() {
        return new g(this.f90255a);
    }
}
