package com.google.android.datatransport.runtime.scheduling.persistence;

import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.datatransport.runtime.j;
import com.google.android.datatransport.runtime.r;
import java.io.Closeable;

@WorkerThread
public interface d extends Closeable {
    @Nullable
    k A3(r rVar, j jVar);

    void E1(Iterable<k> iterable);

    void Y(Iterable<k> iterable);

    void n0(r rVar, long j10);

    Iterable<k> n2(r rVar);

    int o();

    Iterable<r> r0();

    long r1(r rVar);

    boolean w1(r rVar);
}
