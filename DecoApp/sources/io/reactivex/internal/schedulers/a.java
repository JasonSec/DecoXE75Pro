package io.reactivex.internal.schedulers;

import androidx.camera.view.o;
import io.reactivex.annotations.NonNull;
import io.reactivex.h0;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.schedulers.i;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class a extends h0 implements i {

    /* renamed from: c  reason: collision with root package name */
    static final b f90199c;

    /* renamed from: d  reason: collision with root package name */
    private static final String f90200d = "RxComputationThreadPool";

    /* renamed from: e  reason: collision with root package name */
    static final RxThreadFactory f90201e;

    /* renamed from: f  reason: collision with root package name */
    static final String f90202f = "rx2.computation-threads";

    /* renamed from: g  reason: collision with root package name */
    static final int f90203g = b(Runtime.getRuntime().availableProcessors(), Integer.getInteger(f90202f, 0).intValue());

    /* renamed from: h  reason: collision with root package name */
    static final c f90204h;

    /* renamed from: i  reason: collision with root package name */
    private static final String f90205i = "rx2.computation-priority";

    /* renamed from: a  reason: collision with root package name */
    final ThreadFactory f90206a;

    /* renamed from: b  reason: collision with root package name */
    final AtomicReference<b> f90207b;

    /* renamed from: io.reactivex.internal.schedulers.a$a  reason: collision with other inner class name */
    static final class C0562a extends h0.c {

        /* renamed from: a  reason: collision with root package name */
        private final io.reactivex.internal.disposables.b f90208a;

        /* renamed from: b  reason: collision with root package name */
        private final io.reactivex.disposables.a f90209b;

        /* renamed from: c  reason: collision with root package name */
        private final io.reactivex.internal.disposables.b f90210c;

        /* renamed from: d  reason: collision with root package name */
        private final c f90211d;

        /* renamed from: e  reason: collision with root package name */
        volatile boolean f90212e;

        C0562a(c cVar) {
            this.f90211d = cVar;
            io.reactivex.internal.disposables.b bVar = new io.reactivex.internal.disposables.b();
            this.f90208a = bVar;
            io.reactivex.disposables.a aVar = new io.reactivex.disposables.a();
            this.f90209b = aVar;
            io.reactivex.internal.disposables.b bVar2 = new io.reactivex.internal.disposables.b();
            this.f90210c = bVar2;
            bVar2.b(bVar);
            bVar2.b(aVar);
        }

        public void dispose() {
            if (!this.f90212e) {
                this.f90212e = true;
                this.f90210c.dispose();
            }
        }

        public boolean isDisposed() {
            return this.f90212e;
        }

        @NonNull
        public io.reactivex.disposables.b schedule(@NonNull Runnable runnable) {
            if (this.f90212e) {
                return EmptyDisposable.INSTANCE;
            }
            return this.f90211d.a(runnable, 0, TimeUnit.MILLISECONDS, this.f90208a);
        }

        @NonNull
        public io.reactivex.disposables.b schedule(@NonNull Runnable runnable, long j10, @NonNull TimeUnit timeUnit) {
            if (this.f90212e) {
                return EmptyDisposable.INSTANCE;
            }
            return this.f90211d.a(runnable, j10, timeUnit, this.f90209b);
        }
    }

    static final class b implements i {

        /* renamed from: a  reason: collision with root package name */
        final int f90213a;

        /* renamed from: b  reason: collision with root package name */
        final c[] f90214b;

        /* renamed from: c  reason: collision with root package name */
        long f90215c;

        b(int i10, ThreadFactory threadFactory) {
            this.f90213a = i10;
            this.f90214b = new c[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                this.f90214b[i11] = new c(threadFactory);
            }
        }

        public void a(int i10, i.a aVar) {
            int i11 = this.f90213a;
            if (i11 == 0) {
                for (int i12 = 0; i12 < i10; i12++) {
                    aVar.a(i12, a.f90204h);
                }
                return;
            }
            int i13 = ((int) this.f90215c) % i11;
            for (int i14 = 0; i14 < i10; i14++) {
                aVar.a(i14, new C0562a(this.f90214b[i13]));
                i13++;
                if (i13 == i11) {
                    i13 = 0;
                }
            }
            this.f90215c = (long) i13;
        }

        public c b() {
            int i10 = this.f90213a;
            if (i10 == 0) {
                return a.f90204h;
            }
            c[] cVarArr = this.f90214b;
            long j10 = this.f90215c;
            this.f90215c = 1 + j10;
            return cVarArr[(int) (j10 % ((long) i10))];
        }

        public void c() {
            for (c dispose : this.f90214b) {
                dispose.dispose();
            }
        }
    }

    static final class c extends g {
        c(ThreadFactory threadFactory) {
            super(threadFactory);
        }
    }

    static {
        c cVar = new c(new RxThreadFactory("RxComputationShutdown"));
        f90204h = cVar;
        cVar.dispose();
        RxThreadFactory rxThreadFactory = new RxThreadFactory(f90200d, Math.max(1, Math.min(10, Integer.getInteger(f90205i, 5).intValue())), true);
        f90201e = rxThreadFactory;
        b bVar = new b(0, rxThreadFactory);
        f90199c = bVar;
        bVar.c();
    }

    public a() {
        this(f90201e);
    }

    public a(ThreadFactory threadFactory) {
        this.f90206a = threadFactory;
        this.f90207b = new AtomicReference<>(f90199c);
        start();
    }

    static int b(int i10, int i11) {
        return (i11 <= 0 || i11 > i10) ? i10 : i11;
    }

    public void a(int i10, i.a aVar) {
        io.reactivex.internal.functions.a.h(i10, "number > 0 required");
        this.f90207b.get().a(i10, aVar);
    }

    @NonNull
    public h0.c createWorker() {
        return new C0562a(this.f90207b.get().b());
    }

    @NonNull
    public io.reactivex.disposables.b scheduleDirect(@NonNull Runnable runnable, long j10, TimeUnit timeUnit) {
        return this.f90207b.get().b().b(runnable, j10, timeUnit);
    }

    @NonNull
    public io.reactivex.disposables.b schedulePeriodicallyDirect(@NonNull Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        return this.f90207b.get().b().c(runnable, j10, j11, timeUnit);
    }

    public void shutdown() {
        b bVar;
        b bVar2;
        do {
            bVar = this.f90207b.get();
            bVar2 = f90199c;
            if (bVar == bVar2) {
                return;
            }
        } while (!o.a(this.f90207b, bVar, bVar2));
        bVar.c();
    }

    public void start() {
        b bVar = new b(f90203g, this.f90206a);
        if (!o.a(this.f90207b, f90199c, bVar)) {
            bVar.c();
        }
    }
}
