package com.google.android.datatransport.runtime.scheduling.persistence;

import com.google.android.datatransport.runtime.j;
import com.google.android.datatransport.runtime.r;
import com.google.auto.value.AutoValue;

@AutoValue
public abstract class k {
    public static k a(long j10, r rVar, j jVar) {
        return new b(j10, rVar, jVar);
    }

    public abstract j b();

    public abstract long c();

    public abstract r d();
}
