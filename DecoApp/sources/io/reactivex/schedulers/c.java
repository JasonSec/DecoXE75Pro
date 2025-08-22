package io.reactivex.schedulers;

import io.reactivex.annotations.NonNull;
import io.reactivex.h0;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.Queue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;

public final class c extends h0 {

    /* renamed from: a  reason: collision with root package name */
    final Queue<b> f90504a = new PriorityBlockingQueue(11);

    /* renamed from: b  reason: collision with root package name */
    long f90505b;

    /* renamed from: c  reason: collision with root package name */
    volatile long f90506c;

    final class a extends h0.c {

        /* renamed from: a  reason: collision with root package name */
        volatile boolean f90507a;

        /* renamed from: io.reactivex.schedulers.c$a$a  reason: collision with other inner class name */
        final class C0565a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final b f90509a;

            C0565a(b bVar) {
                this.f90509a = bVar;
            }

            public void run() {
                c.this.f90504a.remove(this.f90509a);
            }
        }

        a() {
        }

        public void dispose() {
            this.f90507a = true;
        }

        public boolean isDisposed() {
            return this.f90507a;
        }

        public long now(@NonNull TimeUnit timeUnit) {
            return c.this.now(timeUnit);
        }

        @NonNull
        public io.reactivex.disposables.b schedule(@NonNull Runnable runnable) {
            if (this.f90507a) {
                return EmptyDisposable.INSTANCE;
            }
            c cVar = c.this;
            long j10 = cVar.f90505b;
            cVar.f90505b = 1 + j10;
            b bVar = new b(this, 0, runnable, j10);
            c.this.f90504a.add(bVar);
            return io.reactivex.disposables.c.f(new C0565a(bVar));
        }

        @NonNull
        public io.reactivex.disposables.b schedule(@NonNull Runnable runnable, long j10, @NonNull TimeUnit timeUnit) {
            if (this.f90507a) {
                return EmptyDisposable.INSTANCE;
            }
            long nanos = c.this.f90506c + timeUnit.toNanos(j10);
            c cVar = c.this;
            long j11 = cVar.f90505b;
            cVar.f90505b = 1 + j11;
            b bVar = new b(this, nanos, runnable, j11);
            c.this.f90504a.add(bVar);
            return io.reactivex.disposables.c.f(new C0565a(bVar));
        }
    }

    static final class b implements Comparable<b> {

        /* renamed from: a  reason: collision with root package name */
        final long f90511a;

        /* renamed from: b  reason: collision with root package name */
        final Runnable f90512b;

        /* renamed from: c  reason: collision with root package name */
        final a f90513c;

        /* renamed from: d  reason: collision with root package name */
        final long f90514d;

        b(a aVar, long j10, Runnable runnable, long j11) {
            this.f90511a = j10;
            this.f90512b = runnable;
            this.f90513c = aVar;
            this.f90514d = j11;
        }

        /* renamed from: a */
        public int compareTo(b bVar) {
            long j10 = this.f90511a;
            long j11 = bVar.f90511a;
            return j10 == j11 ? io.reactivex.internal.functions.a.b(this.f90514d, bVar.f90514d) : io.reactivex.internal.functions.a.b(j10, j11);
        }

        public String toString() {
            return String.format("TimedRunnable(time = %d, run = %s)", new Object[]{Long.valueOf(this.f90511a), this.f90512b.toString()});
        }
    }

    public c() {
    }

    public c(long j10, TimeUnit timeUnit) {
        this.f90506c = timeUnit.toNanos(j10);
    }

    private void e(long j10) {
        while (true) {
            b peek = this.f90504a.peek();
            if (peek == null) {
                break;
            }
            long j11 = peek.f90511a;
            if (j11 > j10) {
                break;
            }
            if (j11 == 0) {
                j11 = this.f90506c;
            }
            this.f90506c = j11;
            this.f90504a.remove(peek);
            if (!peek.f90513c.f90507a) {
                peek.f90512b.run();
            }
        }
        this.f90506c = j10;
    }

    public void b(long j10, TimeUnit timeUnit) {
        c(this.f90506c + timeUnit.toNanos(j10), TimeUnit.NANOSECONDS);
    }

    public void c(long j10, TimeUnit timeUnit) {
        e(timeUnit.toNanos(j10));
    }

    @NonNull
    public h0.c createWorker() {
        return new a();
    }

    public void d() {
        e(this.f90506c);
    }

    public long now(@NonNull TimeUnit timeUnit) {
        return timeUnit.convert(this.f90506c, TimeUnit.NANOSECONDS);
    }
}
