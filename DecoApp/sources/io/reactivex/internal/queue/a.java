package io.reactivex.internal.queue;

import io.reactivex.annotations.Nullable;
import io.reactivex.internal.util.l;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
import pl.n;

public final class a<T> implements n<T> {

    /* renamed from: i  reason: collision with root package name */
    static final int f90157i = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();

    /* renamed from: j  reason: collision with root package name */
    private static final Object f90158j = new Object();

    /* renamed from: a  reason: collision with root package name */
    final AtomicLong f90159a = new AtomicLong();

    /* renamed from: b  reason: collision with root package name */
    int f90160b;

    /* renamed from: c  reason: collision with root package name */
    long f90161c;

    /* renamed from: d  reason: collision with root package name */
    final int f90162d;

    /* renamed from: e  reason: collision with root package name */
    AtomicReferenceArray<Object> f90163e;

    /* renamed from: f  reason: collision with root package name */
    final int f90164f;

    /* renamed from: g  reason: collision with root package name */
    AtomicReferenceArray<Object> f90165g;

    /* renamed from: h  reason: collision with root package name */
    final AtomicLong f90166h = new AtomicLong();

    public a(int i10) {
        int b10 = l.b(Math.max(8, i10));
        int i11 = b10 - 1;
        AtomicReferenceArray<Object> atomicReferenceArray = new AtomicReferenceArray<>(b10 + 1);
        this.f90163e = atomicReferenceArray;
        this.f90162d = i11;
        a(b10);
        this.f90165g = atomicReferenceArray;
        this.f90164f = i11;
        this.f90161c = (long) (i11 - 1);
        t(0);
    }

    private void a(int i10) {
        this.f90160b = Math.min(i10 / 4, f90157i);
    }

    private static int b(int i10) {
        return i10;
    }

    private static int d(long j10, int i10) {
        return b(((int) j10) & i10);
    }

    private long e() {
        return this.f90166h.get();
    }

    private long f() {
        return this.f90159a.get();
    }

    private long g() {
        return this.f90166h.get();
    }

    private static <E> Object h(AtomicReferenceArray<Object> atomicReferenceArray, int i10) {
        return atomicReferenceArray.get(i10);
    }

    private AtomicReferenceArray<Object> i(AtomicReferenceArray<Object> atomicReferenceArray, int i10) {
        int b10 = b(i10);
        AtomicReferenceArray<Object> atomicReferenceArray2 = (AtomicReferenceArray) h(atomicReferenceArray, b10);
        r(atomicReferenceArray, b10, (Object) null);
        return atomicReferenceArray2;
    }

    private long j() {
        return this.f90159a.get();
    }

    private T l(AtomicReferenceArray<Object> atomicReferenceArray, long j10, int i10) {
        this.f90165g = atomicReferenceArray;
        return h(atomicReferenceArray, d(j10, i10));
    }

    private T n(AtomicReferenceArray<Object> atomicReferenceArray, long j10, int i10) {
        this.f90165g = atomicReferenceArray;
        int d10 = d(j10, i10);
        T h10 = h(atomicReferenceArray, d10);
        if (h10 != null) {
            r(atomicReferenceArray, d10, (Object) null);
            q(j10 + 1);
        }
        return h10;
    }

    private void o(AtomicReferenceArray<Object> atomicReferenceArray, long j10, int i10, T t10, long j11) {
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
        this.f90163e = atomicReferenceArray2;
        this.f90161c = (j11 + j10) - 1;
        r(atomicReferenceArray2, i10, t10);
        s(atomicReferenceArray, atomicReferenceArray2);
        r(atomicReferenceArray, i10, f90158j);
        t(j10 + 1);
    }

    private void q(long j10) {
        this.f90166h.lazySet(j10);
    }

    private static void r(AtomicReferenceArray<Object> atomicReferenceArray, int i10, Object obj) {
        atomicReferenceArray.lazySet(i10, obj);
    }

    private void s(AtomicReferenceArray<Object> atomicReferenceArray, AtomicReferenceArray<Object> atomicReferenceArray2) {
        r(atomicReferenceArray, b(atomicReferenceArray.length() - 1), atomicReferenceArray2);
    }

    private void t(long j10) {
        this.f90159a.lazySet(j10);
    }

    private boolean u(AtomicReferenceArray<Object> atomicReferenceArray, T t10, long j10, int i10) {
        r(atomicReferenceArray, i10, t10);
        t(j10 + 1);
        return true;
    }

    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    public boolean isEmpty() {
        return j() == g();
    }

    public boolean offer(T t10) {
        if (t10 != null) {
            AtomicReferenceArray<Object> atomicReferenceArray = this.f90163e;
            long f10 = f();
            int i10 = this.f90162d;
            int d10 = d(f10, i10);
            if (f10 < this.f90161c) {
                return u(atomicReferenceArray, t10, f10, d10);
            }
            long j10 = ((long) this.f90160b) + f10;
            if (h(atomicReferenceArray, d(j10, i10)) == null) {
                this.f90161c = j10 - 1;
                return u(atomicReferenceArray, t10, f10, d10);
            } else if (h(atomicReferenceArray, d(1 + f10, i10)) == null) {
                return u(atomicReferenceArray, t10, f10, d10);
            } else {
                o(atomicReferenceArray, f10, d10, t10, (long) i10);
                return true;
            }
        } else {
            throw new NullPointerException("Null is not a valid element");
        }
    }

    public boolean offer(T t10, T t11) {
        int i10;
        AtomicReferenceArray<Object> atomicReferenceArray = this.f90163e;
        long j10 = j();
        int i11 = this.f90162d;
        long j11 = 2 + j10;
        if (h(atomicReferenceArray, d(j11, i11)) == null) {
            i10 = d(j10, i11);
            r(atomicReferenceArray, i10 + 1, t11);
        } else {
            AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
            this.f90163e = atomicReferenceArray2;
            i10 = d(j10, i11);
            r(atomicReferenceArray2, i10 + 1, t11);
            r(atomicReferenceArray2, i10, t10);
            s(atomicReferenceArray, atomicReferenceArray2);
            t10 = f90158j;
        }
        r(atomicReferenceArray, i10, t10);
        t(j11);
        return true;
    }

    public int p() {
        long g10 = g();
        while (true) {
            long j10 = j();
            long g11 = g();
            if (g10 == g11) {
                return (int) (j10 - g11);
            }
            g10 = g11;
        }
    }

    public T peek() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f90165g;
        long e10 = e();
        int i10 = this.f90164f;
        T h10 = h(atomicReferenceArray, d(e10, i10));
        return h10 == f90158j ? l(i(atomicReferenceArray, i10 + 1), e10, i10) : h10;
    }

    @Nullable
    public T poll() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f90165g;
        long e10 = e();
        int i10 = this.f90164f;
        int d10 = d(e10, i10);
        T h10 = h(atomicReferenceArray, d10);
        boolean z10 = h10 == f90158j;
        if (h10 != null && !z10) {
            r(atomicReferenceArray, d10, (Object) null);
            q(e10 + 1);
            return h10;
        } else if (z10) {
            return n(i(atomicReferenceArray, i10 + 1), e10, i10);
        } else {
            return null;
        }
    }
}
