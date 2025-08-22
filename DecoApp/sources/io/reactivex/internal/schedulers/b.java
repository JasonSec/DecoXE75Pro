package io.reactivex.internal.schedulers;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

final class b implements Future<Object> {

    /* renamed from: a  reason: collision with root package name */
    final io.reactivex.disposables.b f90216a;

    b(io.reactivex.disposables.b bVar) {
        this.f90216a = bVar;
    }

    public boolean cancel(boolean z10) {
        this.f90216a.dispose();
        return false;
    }

    public Object get() throws InterruptedException, ExecutionException {
        return null;
    }

    public Object get(long j10, TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
        return null;
    }

    public boolean isCancelled() {
        return false;
    }

    public boolean isDone() {
        return false;
    }
}
