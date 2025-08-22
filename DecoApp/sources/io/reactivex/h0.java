package io.reactivex;

import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.schedulers.SchedulerWhen;
import io.reactivex.internal.schedulers.g;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.TimeUnit;
import ol.o;

public abstract class h0 {
    static final long CLOCK_DRIFT_TOLERANCE_NANOSECONDS = TimeUnit.MINUTES.toNanos(Long.getLong("rx2.scheduler.drift-tolerance", 15).longValue());
    static boolean IS_DRIFT_USE_NANOTIME = Boolean.getBoolean("rx2.scheduler.use-nanotime");

    static final class a implements io.reactivex.disposables.b, Runnable, io.reactivex.schedulers.a {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        final Runnable f87944a;
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        final c f87945b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        Thread f87946c;

        a(@NonNull Runnable runnable, @NonNull c cVar) {
            this.f87944a = runnable;
            this.f87945b = cVar;
        }

        public void dispose() {
            if (this.f87946c == Thread.currentThread()) {
                c cVar = this.f87945b;
                if (cVar instanceof g) {
                    ((g) cVar).d();
                    return;
                }
            }
            this.f87945b.dispose();
        }

        public Runnable getWrappedRunnable() {
            return this.f87944a;
        }

        public boolean isDisposed() {
            return this.f87945b.isDisposed();
        }

        public void run() {
            this.f87946c = Thread.currentThread();
            try {
                this.f87944a.run();
            } finally {
                dispose();
                this.f87946c = null;
            }
        }
    }

    static final class b implements io.reactivex.disposables.b, Runnable, io.reactivex.schedulers.a {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        final Runnable f87947a;
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        final c f87948b;

        /* renamed from: c  reason: collision with root package name */
        volatile boolean f87949c;

        b(@NonNull Runnable runnable, @NonNull c cVar) {
            this.f87947a = runnable;
            this.f87948b = cVar;
        }

        public void dispose() {
            this.f87949c = true;
            this.f87948b.dispose();
        }

        public Runnable getWrappedRunnable() {
            return this.f87947a;
        }

        public boolean isDisposed() {
            return this.f87949c;
        }

        public void run() {
            if (!this.f87949c) {
                try {
                    this.f87947a.run();
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.f87948b.dispose();
                    throw ExceptionHelper.f(th2);
                }
            }
        }
    }

    public static abstract class c implements io.reactivex.disposables.b {

        final class a implements Runnable, io.reactivex.schedulers.a {
            @NonNull

            /* renamed from: a  reason: collision with root package name */
            final Runnable f87950a;
            @NonNull

            /* renamed from: b  reason: collision with root package name */
            final SequentialDisposable f87951b;

            /* renamed from: c  reason: collision with root package name */
            final long f87952c;

            /* renamed from: d  reason: collision with root package name */
            long f87953d;

            /* renamed from: e  reason: collision with root package name */
            long f87954e;

            /* renamed from: f  reason: collision with root package name */
            long f87955f;

            a(long j10, @NonNull Runnable runnable, long j11, @NonNull SequentialDisposable sequentialDisposable, long j12) {
                this.f87950a = runnable;
                this.f87951b = sequentialDisposable;
                this.f87952c = j12;
                this.f87954e = j11;
                this.f87955f = j10;
            }

            public Runnable getWrappedRunnable() {
                return this.f87950a;
            }

            public void run() {
                long j10;
                this.f87950a.run();
                if (!this.f87951b.isDisposed()) {
                    c cVar = c.this;
                    TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                    long now = cVar.now(timeUnit);
                    long j11 = h0.CLOCK_DRIFT_TOLERANCE_NANOSECONDS;
                    long j12 = this.f87954e;
                    if (now + j11 >= j12) {
                        long j13 = this.f87952c;
                        if (now < j12 + j13 + j11) {
                            long j14 = this.f87955f;
                            long j15 = this.f87953d + 1;
                            this.f87953d = j15;
                            j10 = j14 + (j15 * j13);
                            this.f87954e = now;
                            this.f87951b.replace(c.this.schedule(this, j10 - now, timeUnit));
                        }
                    }
                    long j16 = this.f87952c;
                    long j17 = now + j16;
                    long j18 = this.f87953d + 1;
                    this.f87953d = j18;
                    this.f87955f = j17 - (j16 * j18);
                    j10 = j17;
                    this.f87954e = now;
                    this.f87951b.replace(c.this.schedule(this, j10 - now, timeUnit));
                }
            }
        }

        public long now(@NonNull TimeUnit timeUnit) {
            return h0.computeNow(timeUnit);
        }

        @NonNull
        public io.reactivex.disposables.b schedule(@NonNull Runnable runnable) {
            return schedule(runnable, 0, TimeUnit.NANOSECONDS);
        }

        @NonNull
        public abstract io.reactivex.disposables.b schedule(@NonNull Runnable runnable, long j10, @NonNull TimeUnit timeUnit);

        @NonNull
        public io.reactivex.disposables.b schedulePeriodically(@NonNull Runnable runnable, long j10, long j11, @NonNull TimeUnit timeUnit) {
            long j12 = j10;
            TimeUnit timeUnit2 = timeUnit;
            SequentialDisposable sequentialDisposable = new SequentialDisposable();
            SequentialDisposable sequentialDisposable2 = new SequentialDisposable(sequentialDisposable);
            Runnable b02 = io.reactivex.plugins.a.b0(runnable);
            long nanos = timeUnit2.toNanos(j11);
            long now = now(TimeUnit.NANOSECONDS);
            SequentialDisposable sequentialDisposable3 = sequentialDisposable;
            a aVar = r0;
            a aVar2 = new a(now + timeUnit2.toNanos(j12), b02, now, sequentialDisposable2, nanos);
            io.reactivex.disposables.b schedule = schedule(aVar, j12, timeUnit2);
            if (schedule == EmptyDisposable.INSTANCE) {
                return schedule;
            }
            sequentialDisposable3.replace(schedule);
            return sequentialDisposable2;
        }
    }

    public static long clockDriftTolerance() {
        return CLOCK_DRIFT_TOLERANCE_NANOSECONDS;
    }

    static long computeNow(TimeUnit timeUnit) {
        long nanoTime;
        TimeUnit timeUnit2;
        if (!IS_DRIFT_USE_NANOTIME) {
            nanoTime = System.currentTimeMillis();
            timeUnit2 = TimeUnit.MILLISECONDS;
        } else {
            nanoTime = System.nanoTime();
            timeUnit2 = TimeUnit.NANOSECONDS;
        }
        return timeUnit.convert(nanoTime, timeUnit2);
    }

    @NonNull
    public abstract c createWorker();

    public long now(@NonNull TimeUnit timeUnit) {
        return computeNow(timeUnit);
    }

    @NonNull
    public io.reactivex.disposables.b scheduleDirect(@NonNull Runnable runnable) {
        return scheduleDirect(runnable, 0, TimeUnit.NANOSECONDS);
    }

    @NonNull
    public io.reactivex.disposables.b scheduleDirect(@NonNull Runnable runnable, long j10, @NonNull TimeUnit timeUnit) {
        c createWorker = createWorker();
        a aVar = new a(io.reactivex.plugins.a.b0(runnable), createWorker);
        createWorker.schedule(aVar, j10, timeUnit);
        return aVar;
    }

    @NonNull
    public io.reactivex.disposables.b schedulePeriodicallyDirect(@NonNull Runnable runnable, long j10, long j11, @NonNull TimeUnit timeUnit) {
        c createWorker = createWorker();
        b bVar = new b(io.reactivex.plugins.a.b0(runnable), createWorker);
        io.reactivex.disposables.b schedulePeriodically = createWorker.schedulePeriodically(bVar, j10, j11, timeUnit);
        return schedulePeriodically == EmptyDisposable.INSTANCE ? schedulePeriodically : bVar;
    }

    public void shutdown() {
    }

    public void start() {
    }

    @NonNull
    public <S extends h0 & io.reactivex.disposables.b> S when(@NonNull o<j<j<a>>, a> oVar) {
        return new SchedulerWhen(oVar, this);
    }
}
