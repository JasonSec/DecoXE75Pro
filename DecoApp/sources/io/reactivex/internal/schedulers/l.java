package io.reactivex.internal.schedulers;

import io.reactivex.annotations.NonNull;
import io.reactivex.h0;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public final class l extends h0 {

    /* renamed from: a  reason: collision with root package name */
    private static final l f90273a = new l();

    static final class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final Runnable f90274a;

        /* renamed from: b  reason: collision with root package name */
        private final c f90275b;

        /* renamed from: c  reason: collision with root package name */
        private final long f90276c;

        a(Runnable runnable, c cVar, long j10) {
            this.f90274a = runnable;
            this.f90275b = cVar;
            this.f90276c = j10;
        }

        public void run() {
            if (!this.f90275b.f90284d) {
                long now = this.f90275b.now(TimeUnit.MILLISECONDS);
                long j10 = this.f90276c;
                if (j10 > now) {
                    try {
                        Thread.sleep(j10 - now);
                    } catch (InterruptedException e10) {
                        Thread.currentThread().interrupt();
                        io.reactivex.plugins.a.Y(e10);
                        return;
                    }
                }
                if (!this.f90275b.f90284d) {
                    this.f90274a.run();
                }
            }
        }
    }

    static final class b implements Comparable<b> {

        /* renamed from: a  reason: collision with root package name */
        final Runnable f90277a;

        /* renamed from: b  reason: collision with root package name */
        final long f90278b;

        /* renamed from: c  reason: collision with root package name */
        final int f90279c;

        /* renamed from: d  reason: collision with root package name */
        volatile boolean f90280d;

        b(Runnable runnable, Long l10, int i10) {
            this.f90277a = runnable;
            this.f90278b = l10.longValue();
            this.f90279c = i10;
        }

        /* renamed from: a */
        public int compareTo(b bVar) {
            int b10 = io.reactivex.internal.functions.a.b(this.f90278b, bVar.f90278b);
            return b10 == 0 ? io.reactivex.internal.functions.a.a(this.f90279c, bVar.f90279c) : b10;
        }
    }

    static final class c extends h0.c implements io.reactivex.disposables.b {

        /* renamed from: a  reason: collision with root package name */
        final PriorityBlockingQueue<b> f90281a = new PriorityBlockingQueue<>();

        /* renamed from: b  reason: collision with root package name */
        private final AtomicInteger f90282b = new AtomicInteger();

        /* renamed from: c  reason: collision with root package name */
        final AtomicInteger f90283c = new AtomicInteger();

        /* renamed from: d  reason: collision with root package name */
        volatile boolean f90284d;

        final class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final b f90285a;

            a(b bVar) {
                this.f90285a = bVar;
            }

            public void run() {
                this.f90285a.f90280d = true;
                c.this.f90281a.remove(this.f90285a);
            }
        }

        c() {
        }

        /* access modifiers changed from: package-private */
        public io.reactivex.disposables.b a(Runnable runnable, long j10) {
            if (this.f90284d) {
                return EmptyDisposable.INSTANCE;
            }
            b bVar = new b(runnable, Long.valueOf(j10), this.f90283c.incrementAndGet());
            this.f90281a.add(bVar);
            if (this.f90282b.getAndIncrement() != 0) {
                return io.reactivex.disposables.c.f(new a(bVar));
            }
            int i10 = 1;
            while (!this.f90284d) {
                b poll = this.f90281a.poll();
                if (poll == null) {
                    i10 = this.f90282b.addAndGet(-i10);
                    if (i10 == 0) {
                        return EmptyDisposable.INSTANCE;
                    }
                } else if (!poll.f90280d) {
                    poll.f90277a.run();
                }
            }
            this.f90281a.clear();
            return EmptyDisposable.INSTANCE;
        }

        public void dispose() {
            this.f90284d = true;
        }

        public boolean isDisposed() {
            return this.f90284d;
        }

        @NonNull
        public io.reactivex.disposables.b schedule(@NonNull Runnable runnable) {
            return a(runnable, now(TimeUnit.MILLISECONDS));
        }

        @NonNull
        public io.reactivex.disposables.b schedule(@NonNull Runnable runnable, long j10, @NonNull TimeUnit timeUnit) {
            long now = now(TimeUnit.MILLISECONDS) + timeUnit.toMillis(j10);
            return a(new a(runnable, this, now), now);
        }
    }

    l() {
    }

    public static l b() {
        return f90273a;
    }

    @NonNull
    public h0.c createWorker() {
        return new c();
    }

    @NonNull
    public io.reactivex.disposables.b scheduleDirect(@NonNull Runnable runnable) {
        io.reactivex.plugins.a.b0(runnable).run();
        return EmptyDisposable.INSTANCE;
    }

    @NonNull
    public io.reactivex.disposables.b scheduleDirect(@NonNull Runnable runnable, long j10, TimeUnit timeUnit) {
        try {
            timeUnit.sleep(j10);
            io.reactivex.plugins.a.b0(runnable).run();
        } catch (InterruptedException e10) {
            Thread.currentThread().interrupt();
            io.reactivex.plugins.a.Y(e10);
        }
        return EmptyDisposable.INSTANCE;
    }
}
