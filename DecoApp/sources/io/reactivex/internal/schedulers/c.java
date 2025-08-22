package io.reactivex.internal.schedulers;

import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.b;
import io.reactivex.h0;
import java.util.concurrent.TimeUnit;

public final class c extends h0 {

    /* renamed from: a  reason: collision with root package name */
    public static final h0 f90217a = new c();

    /* renamed from: b  reason: collision with root package name */
    static final h0.c f90218b = new a();

    /* renamed from: c  reason: collision with root package name */
    static final b f90219c;

    static final class a extends h0.c {
        a() {
        }

        public void dispose() {
        }

        public boolean isDisposed() {
            return false;
        }

        @NonNull
        public b schedule(@NonNull Runnable runnable) {
            runnable.run();
            return c.f90219c;
        }

        @NonNull
        public b schedule(@NonNull Runnable runnable, long j10, @NonNull TimeUnit timeUnit) {
            throw new UnsupportedOperationException("This scheduler doesn't support delayed execution");
        }

        @NonNull
        public b schedulePeriodically(@NonNull Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
            throw new UnsupportedOperationException("This scheduler doesn't support periodic execution");
        }
    }

    static {
        b b10 = io.reactivex.disposables.c.b();
        f90219c = b10;
        b10.dispose();
    }

    private c() {
    }

    @NonNull
    public h0.c createWorker() {
        return f90218b;
    }

    @NonNull
    public b scheduleDirect(@NonNull Runnable runnable) {
        runnable.run();
        return f90219c;
    }

    @NonNull
    public b scheduleDirect(@NonNull Runnable runnable, long j10, TimeUnit timeUnit) {
        throw new UnsupportedOperationException("This scheduler doesn't support delayed execution");
    }

    @NonNull
    public b schedulePeriodicallyDirect(@NonNull Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        throw new UnsupportedOperationException("This scheduler doesn't support periodic execution");
    }
}
