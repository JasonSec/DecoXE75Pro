package io.reactivex.internal.util;

import io.reactivex.disposables.b;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.g0;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.queue.a;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;
import ol.e;
import org.reactivestreams.p;
import org.reactivestreams.q;
import pl.o;

public final class n {

    /* renamed from: a  reason: collision with root package name */
    static final long f90355a = Long.MIN_VALUE;

    /* renamed from: b  reason: collision with root package name */
    static final long f90356b = Long.MAX_VALUE;

    private n() {
        throw new IllegalStateException("No instances!");
    }

    public static <T, U> boolean a(boolean z10, boolean z11, g0<?> g0Var, boolean z12, o<?> oVar, b bVar, j<T, U> jVar) {
        if (jVar.i()) {
            oVar.clear();
            bVar.dispose();
            return true;
        } else if (!z10) {
            return false;
        } else {
            if (!z12) {
                Throwable e10 = jVar.e();
                if (e10 != null) {
                    oVar.clear();
                    if (bVar != null) {
                        bVar.dispose();
                    }
                    g0Var.onError(e10);
                    return true;
                } else if (!z11) {
                    return false;
                } else {
                    if (bVar != null) {
                        bVar.dispose();
                    }
                    g0Var.onComplete();
                    return true;
                }
            } else if (!z11) {
                return false;
            } else {
                if (bVar != null) {
                    bVar.dispose();
                }
                Throwable e11 = jVar.e();
                if (e11 != null) {
                    g0Var.onError(e11);
                } else {
                    g0Var.onComplete();
                }
                return true;
            }
        }
    }

    public static <T, U> boolean b(boolean z10, boolean z11, p<?> pVar, boolean z12, o<?> oVar, m<T, U> mVar) {
        if (mVar.i()) {
            oVar.clear();
            return true;
        } else if (!z10) {
            return false;
        } else {
            if (!z12) {
                Throwable e10 = mVar.e();
                if (e10 != null) {
                    oVar.clear();
                    pVar.onError(e10);
                    return true;
                } else if (!z11) {
                    return false;
                } else {
                    pVar.onComplete();
                    return true;
                }
            } else if (!z11) {
                return false;
            } else {
                Throwable e11 = mVar.e();
                if (e11 != null) {
                    pVar.onError(e11);
                } else {
                    pVar.onComplete();
                }
                return true;
            }
        }
    }

    public static <T> o<T> c(int i10) {
        return i10 < 0 ? new a(-i10) : new SpscArrayQueue(i10);
    }

    public static <T, U> void d(pl.n<T> nVar, g0<? super U> g0Var, boolean z10, b bVar, j<T, U> jVar) {
        int i10 = 1;
        while (!a(jVar.h(), nVar.isEmpty(), g0Var, z10, nVar, bVar, jVar)) {
            while (true) {
                boolean h10 = jVar.h();
                T poll = nVar.poll();
                boolean z11 = poll == null;
                if (!a(h10, z11, g0Var, z10, nVar, bVar, jVar)) {
                    if (z11) {
                        i10 = jVar.f(-i10);
                        if (i10 == 0) {
                            return;
                        }
                    } else {
                        jVar.j(g0Var, poll);
                    }
                } else {
                    return;
                }
            }
        }
    }

    public static <T, U> void e(pl.n<T> nVar, p<? super U> pVar, boolean z10, b bVar, m<T, U> mVar) {
        int i10 = 1;
        while (true) {
            boolean h10 = mVar.h();
            T poll = nVar.poll();
            boolean z11 = poll == null;
            if (b(h10, z11, pVar, z10, nVar, mVar)) {
                if (bVar != null) {
                    bVar.dispose();
                    return;
                }
                return;
            } else if (z11) {
                i10 = mVar.f(-i10);
                if (i10 == 0) {
                    return;
                }
            } else {
                long d10 = mVar.d();
                if (d10 == 0) {
                    nVar.clear();
                    if (bVar != null) {
                        bVar.dispose();
                    }
                    pVar.onError(new MissingBackpressureException("Could not emit value due to lack of requests."));
                    return;
                } else if (mVar.a(pVar, poll) && d10 != Long.MAX_VALUE) {
                    mVar.b(1);
                }
            }
        }
    }

    static boolean f(e eVar) {
        try {
            return eVar.a();
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            return true;
        }
    }

    public static <T> void g(p<? super T> pVar, Queue<T> queue, AtomicLong atomicLong, e eVar) {
        long j10;
        long j11;
        if (queue.isEmpty()) {
            pVar.onComplete();
        } else if (!h(atomicLong.get(), pVar, queue, atomicLong, eVar)) {
            do {
                j10 = atomicLong.get();
                if ((j10 & Long.MIN_VALUE) == 0) {
                    j11 = j10 | Long.MIN_VALUE;
                } else {
                    return;
                }
            } while (!atomicLong.compareAndSet(j10, j11));
            if (j10 != 0) {
                h(j11, pVar, queue, atomicLong, eVar);
            }
        }
    }

    static <T> boolean h(long j10, p<? super T> pVar, Queue<T> queue, AtomicLong atomicLong, e eVar) {
        long j11 = j10 & Long.MIN_VALUE;
        while (true) {
            if (j11 != j10) {
                if (f(eVar)) {
                    return true;
                }
                T poll = queue.poll();
                if (poll == null) {
                    pVar.onComplete();
                    return true;
                }
                pVar.onNext(poll);
                j11++;
            } else if (f(eVar)) {
                return true;
            } else {
                if (queue.isEmpty()) {
                    pVar.onComplete();
                    return true;
                }
                j10 = atomicLong.get();
                if (j10 == j11) {
                    long addAndGet = atomicLong.addAndGet(-(j11 & Long.MAX_VALUE));
                    if ((Long.MAX_VALUE & addAndGet) == 0) {
                        return false;
                    }
                    j10 = addAndGet;
                    j11 = addAndGet & Long.MIN_VALUE;
                } else {
                    continue;
                }
            }
        }
    }

    public static <T> boolean i(long j10, p<? super T> pVar, Queue<T> queue, AtomicLong atomicLong, e eVar) {
        long j11;
        long j12 = j10;
        do {
            j11 = atomicLong.get();
        } while (!atomicLong.compareAndSet(j11, b.c(Long.MAX_VALUE & j11, j10) | (j11 & Long.MIN_VALUE)));
        if (j11 != Long.MIN_VALUE) {
            return false;
        }
        h(j12 | Long.MIN_VALUE, pVar, queue, atomicLong, eVar);
        return true;
    }

    public static void j(q qVar, int i10) {
        qVar.request(i10 < 0 ? Long.MAX_VALUE : (long) i10);
    }
}
