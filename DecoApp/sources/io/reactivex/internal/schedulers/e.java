package io.reactivex.internal.schedulers;

import androidx.camera.view.o;
import io.reactivex.annotations.NonNull;
import io.reactivex.h0;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public final class e extends h0 {

    /* renamed from: c  reason: collision with root package name */
    private static final String f90226c = "RxCachedThreadScheduler";

    /* renamed from: d  reason: collision with root package name */
    static final RxThreadFactory f90227d;

    /* renamed from: e  reason: collision with root package name */
    private static final String f90228e = "RxCachedWorkerPoolEvictor";

    /* renamed from: f  reason: collision with root package name */
    static final RxThreadFactory f90229f;

    /* renamed from: g  reason: collision with root package name */
    private static final String f90230g = "rx2.io-keep-alive-time";

    /* renamed from: h  reason: collision with root package name */
    public static final long f90231h = 60;

    /* renamed from: i  reason: collision with root package name */
    private static final long f90232i = Long.getLong(f90230g, 60).longValue();

    /* renamed from: j  reason: collision with root package name */
    private static final TimeUnit f90233j = TimeUnit.SECONDS;

    /* renamed from: k  reason: collision with root package name */
    static final c f90234k;

    /* renamed from: l  reason: collision with root package name */
    private static final String f90235l = "rx2.io-priority";

    /* renamed from: m  reason: collision with root package name */
    private static final String f90236m = "rx2.io-scheduled-release";

    /* renamed from: n  reason: collision with root package name */
    static boolean f90237n = Boolean.getBoolean(f90236m);

    /* renamed from: o  reason: collision with root package name */
    static final a f90238o;

    /* renamed from: a  reason: collision with root package name */
    final ThreadFactory f90239a;

    /* renamed from: b  reason: collision with root package name */
    final AtomicReference<a> f90240b;

    static final class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final long f90241a;

        /* renamed from: b  reason: collision with root package name */
        private final ConcurrentLinkedQueue<c> f90242b;

        /* renamed from: c  reason: collision with root package name */
        final io.reactivex.disposables.a f90243c;

        /* renamed from: d  reason: collision with root package name */
        private final ScheduledExecutorService f90244d;

        /* renamed from: e  reason: collision with root package name */
        private final Future<?> f90245e;

        /* renamed from: f  reason: collision with root package name */
        private final ThreadFactory f90246f;

        a(long j10, TimeUnit timeUnit, ThreadFactory threadFactory) {
            ScheduledFuture<?> scheduledFuture;
            ScheduledExecutorService scheduledExecutorService;
            long nanos = timeUnit != null ? timeUnit.toNanos(j10) : 0;
            this.f90241a = nanos;
            this.f90242b = new ConcurrentLinkedQueue<>();
            this.f90243c = new io.reactivex.disposables.a();
            this.f90246f = threadFactory;
            if (timeUnit != null) {
                scheduledExecutorService = Executors.newScheduledThreadPool(1, e.f90229f);
                scheduledFuture = scheduledExecutorService.scheduleWithFixedDelay(this, nanos, nanos, TimeUnit.NANOSECONDS);
            } else {
                scheduledExecutorService = null;
                scheduledFuture = null;
            }
            this.f90244d = scheduledExecutorService;
            this.f90245e = scheduledFuture;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            if (!this.f90242b.isEmpty()) {
                long c10 = c();
                Iterator<c> it2 = this.f90242b.iterator();
                while (it2.hasNext()) {
                    c next = it2.next();
                    if (next.e() > c10) {
                        return;
                    }
                    if (this.f90242b.remove(next)) {
                        this.f90243c.a(next);
                    }
                }
            }
        }

        /* access modifiers changed from: package-private */
        public c b() {
            if (this.f90243c.isDisposed()) {
                return e.f90234k;
            }
            while (!this.f90242b.isEmpty()) {
                c poll = this.f90242b.poll();
                if (poll != null) {
                    return poll;
                }
            }
            c cVar = new c(this.f90246f);
            this.f90243c.b(cVar);
            return cVar;
        }

        /* access modifiers changed from: package-private */
        public long c() {
            return System.nanoTime();
        }

        /* access modifiers changed from: package-private */
        public void d(c cVar) {
            cVar.f(c() + this.f90241a);
            this.f90242b.offer(cVar);
        }

        /* access modifiers changed from: package-private */
        public void e() {
            this.f90243c.dispose();
            Future<?> future = this.f90245e;
            if (future != null) {
                future.cancel(true);
            }
            ScheduledExecutorService scheduledExecutorService = this.f90244d;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
            }
        }

        public void run() {
            a();
        }
    }

    static final class b extends h0.c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final io.reactivex.disposables.a f90247a;

        /* renamed from: b  reason: collision with root package name */
        private final a f90248b;

        /* renamed from: c  reason: collision with root package name */
        private final c f90249c;

        /* renamed from: d  reason: collision with root package name */
        final AtomicBoolean f90250d = new AtomicBoolean();

        b(a aVar) {
            this.f90248b = aVar;
            this.f90247a = new io.reactivex.disposables.a();
            this.f90249c = aVar.b();
        }

        public void dispose() {
            if (this.f90250d.compareAndSet(false, true)) {
                this.f90247a.dispose();
                if (e.f90237n) {
                    this.f90249c.a(this, 0, TimeUnit.NANOSECONDS, (io.reactivex.internal.disposables.a) null);
                    return;
                }
                this.f90248b.d(this.f90249c);
            }
        }

        public boolean isDisposed() {
            return this.f90250d.get();
        }

        public void run() {
            this.f90248b.d(this.f90249c);
        }

        @NonNull
        public io.reactivex.disposables.b schedule(@NonNull Runnable runnable, long j10, @NonNull TimeUnit timeUnit) {
            if (this.f90247a.isDisposed()) {
                return EmptyDisposable.INSTANCE;
            }
            return this.f90249c.a(runnable, j10, timeUnit, this.f90247a);
        }
    }

    static final class c extends g {

        /* renamed from: c  reason: collision with root package name */
        private long f90251c = 0;

        c(ThreadFactory threadFactory) {
            super(threadFactory);
        }

        public long e() {
            return this.f90251c;
        }

        public void f(long j10) {
            this.f90251c = j10;
        }
    }

    static {
        c cVar = new c(new RxThreadFactory("RxCachedThreadSchedulerShutdown"));
        f90234k = cVar;
        cVar.dispose();
        int max = Math.max(1, Math.min(10, Integer.getInteger(f90235l, 5).intValue()));
        RxThreadFactory rxThreadFactory = new RxThreadFactory(f90226c, max);
        f90227d = rxThreadFactory;
        f90229f = new RxThreadFactory(f90228e, max);
        a aVar = new a(0, (TimeUnit) null, rxThreadFactory);
        f90238o = aVar;
        aVar.e();
    }

    public e() {
        this(f90227d);
    }

    public e(ThreadFactory threadFactory) {
        this.f90239a = threadFactory;
        this.f90240b = new AtomicReference<>(f90238o);
        start();
    }

    public int b() {
        return this.f90240b.get().f90243c.g();
    }

    @NonNull
    public h0.c createWorker() {
        return new b(this.f90240b.get());
    }

    public void shutdown() {
        a aVar;
        a aVar2;
        do {
            aVar = this.f90240b.get();
            aVar2 = f90238o;
            if (aVar == aVar2) {
                return;
            }
        } while (!o.a(this.f90240b, aVar, aVar2));
        aVar.e();
    }

    public void start() {
        a aVar = new a(f90232i, f90233j, this.f90239a);
        if (!o.a(this.f90240b, f90238o, aVar)) {
            aVar.e();
        }
    }
}
