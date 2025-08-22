package io.reactivex.internal.schedulers;

import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.disposables.b;
import io.reactivex.h0;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.disposables.a;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

public class g extends h0.c implements b {

    /* renamed from: a  reason: collision with root package name */
    private final ScheduledExecutorService f90256a;

    /* renamed from: b  reason: collision with root package name */
    volatile boolean f90257b;

    public g(ThreadFactory threadFactory) {
        this.f90256a = j.a(threadFactory);
    }

    @NonNull
    public ScheduledRunnable a(Runnable runnable, long j10, @NonNull TimeUnit timeUnit, @Nullable a aVar) {
        Future future;
        ScheduledRunnable scheduledRunnable = new ScheduledRunnable(io.reactivex.plugins.a.b0(runnable), aVar);
        if (aVar != null && !aVar.b(scheduledRunnable)) {
            return scheduledRunnable;
        }
        if (j10 <= 0) {
            try {
                future = this.f90256a.submit(scheduledRunnable);
            } catch (RejectedExecutionException e10) {
                if (aVar != null) {
                    aVar.a(scheduledRunnable);
                }
                io.reactivex.plugins.a.Y(e10);
            }
        } else {
            future = this.f90256a.schedule(scheduledRunnable, j10, timeUnit);
        }
        scheduledRunnable.setFuture(future);
        return scheduledRunnable;
    }

    public b b(Runnable runnable, long j10, TimeUnit timeUnit) {
        Future future;
        ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(io.reactivex.plugins.a.b0(runnable));
        if (j10 <= 0) {
            try {
                future = this.f90256a.submit(scheduledDirectTask);
            } catch (RejectedExecutionException e10) {
                io.reactivex.plugins.a.Y(e10);
                return EmptyDisposable.INSTANCE;
            }
        } else {
            future = this.f90256a.schedule(scheduledDirectTask, j10, timeUnit);
        }
        scheduledDirectTask.setFuture(future);
        return scheduledDirectTask;
    }

    public b c(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        Future future;
        Runnable b02 = io.reactivex.plugins.a.b0(runnable);
        if (j11 <= 0) {
            d dVar = new d(b02, this.f90256a);
            if (j10 <= 0) {
                try {
                    future = this.f90256a.submit(dVar);
                } catch (RejectedExecutionException e10) {
                    io.reactivex.plugins.a.Y(e10);
                    return EmptyDisposable.INSTANCE;
                }
            } else {
                future = this.f90256a.schedule(dVar, j10, timeUnit);
            }
            dVar.b(future);
            return dVar;
        }
        ScheduledDirectPeriodicTask scheduledDirectPeriodicTask = new ScheduledDirectPeriodicTask(b02);
        scheduledDirectPeriodicTask.setFuture(this.f90256a.scheduleAtFixedRate(scheduledDirectPeriodicTask, j10, j11, timeUnit));
        return scheduledDirectPeriodicTask;
    }

    public void d() {
        if (!this.f90257b) {
            this.f90257b = true;
            this.f90256a.shutdown();
        }
    }

    public void dispose() {
        if (!this.f90257b) {
            this.f90257b = true;
            this.f90256a.shutdownNow();
        }
    }

    public boolean isDisposed() {
        return this.f90257b;
    }

    @NonNull
    public b schedule(@NonNull Runnable runnable) {
        return schedule(runnable, 0, (TimeUnit) null);
    }

    @NonNull
    public b schedule(@NonNull Runnable runnable, long j10, @NonNull TimeUnit timeUnit) {
        return this.f90257b ? EmptyDisposable.INSTANCE : a(runnable, j10, timeUnit, (a) null);
    }
}
