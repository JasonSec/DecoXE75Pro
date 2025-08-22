package io.reactivex.internal.schedulers;

import androidx.camera.view.o;
import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.b;
import io.reactivex.h0;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class k extends h0 {

    /* renamed from: c  reason: collision with root package name */
    private static final String f90264c = "rx2.single-priority";

    /* renamed from: d  reason: collision with root package name */
    private static final String f90265d = "RxSingleScheduler";

    /* renamed from: e  reason: collision with root package name */
    static final RxThreadFactory f90266e = new RxThreadFactory(f90265d, Math.max(1, Math.min(10, Integer.getInteger(f90264c, 5).intValue())), true);

    /* renamed from: f  reason: collision with root package name */
    static final ScheduledExecutorService f90267f;

    /* renamed from: a  reason: collision with root package name */
    final ThreadFactory f90268a;

    /* renamed from: b  reason: collision with root package name */
    final AtomicReference<ScheduledExecutorService> f90269b;

    static final class a extends h0.c {

        /* renamed from: a  reason: collision with root package name */
        final ScheduledExecutorService f90270a;

        /* renamed from: b  reason: collision with root package name */
        final io.reactivex.disposables.a f90271b = new io.reactivex.disposables.a();

        /* renamed from: c  reason: collision with root package name */
        volatile boolean f90272c;

        a(ScheduledExecutorService scheduledExecutorService) {
            this.f90270a = scheduledExecutorService;
        }

        public void dispose() {
            if (!this.f90272c) {
                this.f90272c = true;
                this.f90271b.dispose();
            }
        }

        public boolean isDisposed() {
            return this.f90272c;
        }

        @NonNull
        public b schedule(@NonNull Runnable runnable, long j10, @NonNull TimeUnit timeUnit) {
            Future future;
            if (this.f90272c) {
                return EmptyDisposable.INSTANCE;
            }
            ScheduledRunnable scheduledRunnable = new ScheduledRunnable(io.reactivex.plugins.a.b0(runnable), this.f90271b);
            this.f90271b.b(scheduledRunnable);
            if (j10 <= 0) {
                try {
                    future = this.f90270a.submit(scheduledRunnable);
                } catch (RejectedExecutionException e10) {
                    dispose();
                    io.reactivex.plugins.a.Y(e10);
                    return EmptyDisposable.INSTANCE;
                }
            } else {
                future = this.f90270a.schedule(scheduledRunnable, j10, timeUnit);
            }
            scheduledRunnable.setFuture(future);
            return scheduledRunnable;
        }
    }

    static {
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(0);
        f90267f = newScheduledThreadPool;
        newScheduledThreadPool.shutdown();
    }

    public k() {
        this(f90266e);
    }

    public k(ThreadFactory threadFactory) {
        AtomicReference<ScheduledExecutorService> atomicReference = new AtomicReference<>();
        this.f90269b = atomicReference;
        this.f90268a = threadFactory;
        atomicReference.lazySet(b(threadFactory));
    }

    static ScheduledExecutorService b(ThreadFactory threadFactory) {
        return j.a(threadFactory);
    }

    @NonNull
    public h0.c createWorker() {
        return new a(this.f90269b.get());
    }

    @NonNull
    public b scheduleDirect(@NonNull Runnable runnable, long j10, TimeUnit timeUnit) {
        Future future;
        ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(io.reactivex.plugins.a.b0(runnable));
        if (j10 <= 0) {
            try {
                future = this.f90269b.get().submit(scheduledDirectTask);
            } catch (RejectedExecutionException e10) {
                io.reactivex.plugins.a.Y(e10);
                return EmptyDisposable.INSTANCE;
            }
        } else {
            future = this.f90269b.get().schedule(scheduledDirectTask, j10, timeUnit);
        }
        scheduledDirectTask.setFuture(future);
        return scheduledDirectTask;
    }

    @NonNull
    public b schedulePeriodicallyDirect(@NonNull Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        Future future;
        Runnable b02 = io.reactivex.plugins.a.b0(runnable);
        if (j11 <= 0) {
            ScheduledExecutorService scheduledExecutorService = this.f90269b.get();
            d dVar = new d(b02, scheduledExecutorService);
            if (j10 <= 0) {
                try {
                    future = scheduledExecutorService.submit(dVar);
                } catch (RejectedExecutionException e10) {
                    io.reactivex.plugins.a.Y(e10);
                    return EmptyDisposable.INSTANCE;
                }
            } else {
                future = scheduledExecutorService.schedule(dVar, j10, timeUnit);
            }
            dVar.b(future);
            return dVar;
        }
        ScheduledDirectPeriodicTask scheduledDirectPeriodicTask = new ScheduledDirectPeriodicTask(b02);
        scheduledDirectPeriodicTask.setFuture(this.f90269b.get().scheduleAtFixedRate(scheduledDirectPeriodicTask, j10, j11, timeUnit));
        return scheduledDirectPeriodicTask;
    }

    public void shutdown() {
        ScheduledExecutorService andSet;
        ScheduledExecutorService scheduledExecutorService = this.f90269b.get();
        ScheduledExecutorService scheduledExecutorService2 = f90267f;
        if (scheduledExecutorService != scheduledExecutorService2 && (andSet = this.f90269b.getAndSet(scheduledExecutorService2)) != scheduledExecutorService2) {
            andSet.shutdownNow();
        }
    }

    public void start() {
        ScheduledExecutorService scheduledExecutorService;
        ScheduledExecutorService scheduledExecutorService2 = null;
        do {
            scheduledExecutorService = this.f90269b.get();
            if (scheduledExecutorService != f90267f) {
                if (scheduledExecutorService2 != null) {
                    scheduledExecutorService2.shutdown();
                    return;
                }
                return;
            } else if (scheduledExecutorService2 == null) {
                scheduledExecutorService2 = b(this.f90268a);
            }
        } while (!o.a(this.f90269b, scheduledExecutorService, scheduledExecutorService2));
    }
}
