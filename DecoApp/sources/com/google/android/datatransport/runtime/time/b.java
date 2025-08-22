package com.google.android.datatransport.runtime.time;

import java.util.concurrent.atomic.AtomicLong;

public class b implements a {

    /* renamed from: a  reason: collision with root package name */
    private final AtomicLong f21434a;

    public b(long j10) {
        this.f21434a = new AtomicLong(j10);
    }

    public long a() {
        return this.f21434a.get();
    }

    public void b(long j10) {
        if (j10 >= 0) {
            this.f21434a.addAndGet(j10);
            return;
        }
        throw new IllegalArgumentException("cannot advance time backwards.");
    }

    public void c() {
        b(1);
    }
}
